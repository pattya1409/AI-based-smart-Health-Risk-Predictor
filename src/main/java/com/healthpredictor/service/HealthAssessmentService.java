package com.healthpredictor.service;

import com.healthpredictor.dto.AssessmentRequest;
import com.healthpredictor.dto.HealthAssessmentDto;
import com.healthpredictor.model.HealthAssessment;
import com.healthpredictor.model.User;
import com.healthpredictor.repository.HealthAssessmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for health assessment operations.
 * 
 * Handles health assessment creation, calculation, and retrieval.
 * 
 * @author HealthPredictor Team
 * @version 1.0
 */
@Service
public class HealthAssessmentService {

    @Autowired
    private HealthAssessmentRepository assessmentRepository;

    /**
     * Calculate BMI from weight and height
     * 
     * @param weight weight in kg
     * @param height height in meters
     * @return calculated BMI value
     */
    public static double calculateBmi(double weight, double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive");
        }
        return Math.round((weight / (height * height)) * 100.0) / 100.0;
    }

    /**
     * Calculate risk score based on health parameters
     * 
     * @param age age of the user
     * @param bmi BMI value
     * @param systolicBp systolic blood pressure
     * @param glucoseLevel glucose level
     * @param cholesterolLevel cholesterol level
     * @return calculated risk score (0-100)
     */
    public static double calculateRiskScore(int age, double bmi, 
                                           int systolicBp, 
                                           Double glucoseLevel, 
                                           Double cholesterolLevel) {
        double score = 0;

        // Age factor (higher age = higher risk)
        if (age >= 60) score += 20;
        else if (age >= 45) score += 10;
        else if (age >= 30) score += 5;

        // BMI factor
        if (bmi >= 35) score += 20;
        else if (bmi >= 30) score += 15;
        else if (bmi >= 25) score += 10;

        // Blood pressure factor
        if (systolicBp >= 180) score += 20;
        else if (systolicBp >= 160) score += 15;
        else if (systolicBp >= 140) score += 10;

        // Glucose factor
        if (glucoseLevel != null && glucoseLevel >= 200) score += 15;
        else if (glucoseLevel != null && glucoseLevel >= 140) score += 10;

        // Cholesterol factor
        if (cholesterolLevel != null && cholesterolLevel >= 240) score += 10;
        else if (cholesterolLevel != null && cholesterolLevel >= 200) score += 5;

        return Math.min(100.0, Math.round(score * 100.0) / 100.0);
    }

    /**
     * Determine risk level based on risk score
     * 
     * @param riskScore the risk score
     * @return risk level string (Low/Medium/High)
     */
    public static String determineRiskLevel(double riskScore) {
        if (riskScore < 30) return "Low";
        else if (riskScore < 60) return "Medium";
        else return "High";
    }

    /**
     * Create a new health assessment
     * 
     * @param assessmentRequest the assessment data
     * @param user the user creating the assessment
     * @return the created assessment DTO
     */
    public HealthAssessmentDto createAssessment(AssessmentRequest assessmentRequest, User user) {
        // Calculate BMI
        double bmi = calculateBmi(assessmentRequest.getWeight(), assessmentRequest.getHeight());

        // Calculate risk score
        double riskScore = calculateRiskScore(
            assessmentRequest.getAge(),
            bmi,
            assessmentRequest.getSystolicBp(),
            assessmentRequest.getGlucoseLevel(),
            assessmentRequest.getCholesterolLevel()
        );

        // Determine risk level
        String riskLevel = determineRiskLevel(riskScore);

        // Create assessment entity
        HealthAssessment assessment = new HealthAssessment();
        assessment.setUser(user);
        assessment.setAge(assessmentRequest.getAge());
        assessment.setWeight(assessmentRequest.getWeight());
        assessment.setHeight(assessmentRequest.getHeight());
        assessment.setBmi(bmi);
        assessment.setSystolicBp(assessmentRequest.getSystolicBp());
        assessment.setDiastolicBp(assessmentRequest.getDiastolicBp());
        assessment.setGlucoseLevel(assessmentRequest.getGlucoseLevel());
        assessment.setCholesterolLevel(assessmentRequest.getCholesterolLevel());
        assessment.setRiskScore(riskScore);
        assessment.setRiskLevel(riskLevel);
        assessment.setAssessmentDate(LocalDate.now());

        HealthAssessment savedAssessment = assessmentRepository.save(assessment);

        return convertToDto(savedAssessment);
    }

    /**
     * Get all assessments for a user
     * 
     * @param user the user
     * @return list of assessment DTOs
     */
    public List<HealthAssessmentDto> getAssessmentsByUser(User user) {
        List<HealthAssessment> assessments = assessmentRepository.findByUser(user);
        return assessments.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get assessment by ID
     * 
     * @param id the assessment ID
     * @return Optional containing the assessment DTO if found
     */
    public java.util.Optional<HealthAssessmentDto> getAssessmentById(Long id) {
        return assessmentRepository.findById(id)
                .map(this::convertToDto);
    }

    /**
     * Delete assessment by ID
     * 
     * @param id the assessment ID
     * @throws RuntimeException if assessment not found
     */
    public void deleteAssessment(Long id) {
        if (!assessmentRepository.existsById(id)) {
            throw new RuntimeException("Assessment not found!");
        }
        assessmentRepository.deleteById(id);
    }

    /**
     * Search assessments by date and risk level
     * 
     * @param user the user
     * @param date the assessment date (optional)
     * @param riskLevel the risk level (optional)
     * @return list of matching assessment DTOs
     */
    public List<HealthAssessmentDto> searchAssessments(User user, 
                                                       LocalDate date, 
                                                       String riskLevel) {
        List<HealthAssessment> assessments;

        if (date != null && riskLevel != null) {
            assessments = assessmentRepository.findByUserAndRiskLevel(user, riskLevel);
            assessments = assessments.stream()
                    .filter(a -> a.getAssessmentDate().equals(date))
                    .collect(java.util.stream.Collectors.toList());
        } else if (date != null) {
            assessments = assessmentRepository.findByAssessmentDate(date);
            assessments = assessments.stream()
                    .filter(a -> a.getUser().getId().equals(user.getId()))
                    .collect(java.util.stream.Collectors.toList());
        } else if (riskLevel != null) {
            assessments = assessmentRepository.findByUserAndRiskLevel(user, riskLevel);
        } else {
            assessments = assessmentRepository.findByUser(user);
        }

        return assessments.stream()
                .map(this::convertToDto)
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * Convert entity to DTO
     * 
     * @param assessment the entity
     * @return the DTO
     */
    private HealthAssessmentDto convertToDto(HealthAssessment assessment) {
        return new HealthAssessmentDto(
            assessment.getId(),
            assessment.getUser().getId(),
            assessment.getAge(),
            assessment.getWeight(),
            assessment.getHeight(),
            assessment.getBmi(),
            assessment.getSystolicBp(),
            assessment.getDiastolicBp(),
            assessment.getGlucoseLevel(),
            assessment.getCholesterolLevel(),
            assessment.getRiskScore(),
            assessment.getRiskLevel(),
            assessment.getAssessmentDate()
        );
    }
}
