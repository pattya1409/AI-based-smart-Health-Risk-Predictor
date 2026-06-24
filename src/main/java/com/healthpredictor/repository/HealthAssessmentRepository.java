package com.healthpredictor.repository;

import com.healthpredictor.model.HealthAssessment;
import com.healthpredictor.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for HealthAssessment entity.
 * 
 * Provides CRUD operations and custom query methods for health assessment data.
 * 
 * @author HealthPredictor Team
 * @version 1.0
 */
@Repository
public interface HealthAssessmentRepository extends JpaRepository<HealthAssessment, Long> {

    /**
     * Find all assessments by user
     * 
     * @param user the user whose assessments to find
     * @return list of health assessments
     */
    List<HealthAssessment> findByUser(User user);

    /**
     * Find assessments by assessment date
     * 
     * @param assessmentDate the date to search for
     * @return list of health assessments on that date
     */
    List<HealthAssessment> findByAssessmentDate(LocalDate assessmentDate);

    /**
     * Find assessments by risk level
     * 
     * @param riskLevel the risk level to search for
     * @return list of health assessments with that risk level
     */
    List<HealthAssessment> findByRiskLevel(String riskLevel);

    /**
     * Find assessments by user and risk level
     * 
     * @param user the user
     * @param riskLevel the risk level to search for
     * @return list of health assessments
     */
    List<HealthAssessment> findByUserAndRiskLevel(User user, String riskLevel);

    /**
     * Find assessments by user and date range
     * 
     * @param user the user
     * @param startDate start date (inclusive)
     * @param endDate end date (inclusive)
     * @return list of health assessments in date range
     */
    List<HealthAssessment> findByUserAndAssessmentDateBetween(
        User user, LocalDate startDate, LocalDate endDate);
}
