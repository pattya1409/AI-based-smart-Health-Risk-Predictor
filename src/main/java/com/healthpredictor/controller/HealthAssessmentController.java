package com.healthpredictor.controller;

import com.healthpredictor.dto.AssessmentRequest;
import com.healthpredictor.dto.HealthAssessmentDto;
import com.healthpredictor.model.User;
import com.healthpredictor.service.HealthAssessmentService;
import com.healthpredictor.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/assessments")
@CrossOrigin(origins = "*")
public class HealthAssessmentController {

    @Autowired
    private HealthAssessmentService assessmentService;

    @Autowired
    private UserService userService;

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return userService.getUserEntityByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping
    public ResponseEntity<HealthAssessmentDto> createAssessment(
            @Valid @RequestBody AssessmentRequest assessmentRequest) {
        try {
            HealthAssessmentDto dto = assessmentService.createAssessment(assessmentRequest, getCurrentUser());
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<List<HealthAssessmentDto>> getAllAssessments() {
        try {
            List<HealthAssessmentDto> assessments = assessmentService.getAssessmentsByUser(getCurrentUser());
            return new ResponseEntity<>(assessments, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<HealthAssessmentDto> getAssessmentById(@PathVariable Long id) {
        try {
            User user = getCurrentUser();
            HealthAssessmentDto assessment = assessmentService.getAssessmentById(id)
                    .orElseThrow(() -> new RuntimeException("Assessment not found"));
            if (!assessment.getUserId().equals(user.getId())) {
                return new ResponseEntity<>(HttpStatus.FORBIDDEN);
            }
            return new ResponseEntity<>(assessment, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssessment(@PathVariable Long id) {
        try {
            User user = getCurrentUser();
            HealthAssessmentDto assessment = assessmentService.getAssessmentById(id)
                    .orElseThrow(() -> new RuntimeException("Assessment not found"));
            if (!assessment.getUserId().equals(user.getId())) {
                return new ResponseEntity<>(HttpStatus.FORBIDDEN);
            }
            assessmentService.deleteAssessment(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<HealthAssessmentDto>> searchAssessments(
            @RequestParam(required = false) LocalDate date,
            @RequestParam(required = false) String riskLevel) {
        try {
            List<HealthAssessmentDto> assessments = assessmentService.searchAssessments(getCurrentUser(), date, riskLevel);
            return new ResponseEntity<>(assessments, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
