package com.healthpredictor.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for HealthAssessmentService
 * 
 * Tests the risk calculation logic and BMI calculation
 * 
 * @author HealthPredictor Team
 * @version 1.0
 */
@SpringBootTest
class HealthAssessmentServiceTest {

    @Test
    void testCalculateBmi() {
        // Test normal BMI
        double bmi1 = HealthAssessmentService.calculateBmi(70.0, 1.75);
        assertEquals(22.86, bmi1, 0.01);

        // Test underweight
        double bmi2 = HealthAssessmentService.calculateBmi(50.0, 1.70);
        assertEquals(17.30, bmi2, 0.01);

        // Test overweight
        double bmi3 = HealthAssessmentService.calculateBmi(90.0, 1.70);
        assertEquals(31.14, bmi3, 0.01);
    }

    @Test
    void testCalculateRiskScore() {
        // Test low risk scenario
        double risk1 = HealthAssessmentService.calculateRiskScore(
            25, 22.0, 120, 90.0, 180.0
        );
        assertTrue(risk1 < 30);

        // Test medium risk scenario
        double risk2 = HealthAssessmentService.calculateRiskScore(
            45, 28.0, 140, 120.0, 200.0
        );
        assertTrue(risk2 >= 30 && risk2 < 60);

        // Test high risk scenario
        double risk3 = HealthAssessmentService.calculateRiskScore(
            65, 35.0, 180, 200.0, 250.0
        );
        assertTrue(risk3 >= 60);
    }

    @Test
    void testDetermineRiskLevel() {
        // Test low risk level
        String level1 = HealthAssessmentService.determineRiskLevel(25.0);
        assertEquals("Low", level1);

        // Test medium risk level
        String level2 = HealthAssessmentService.determineRiskLevel(45.0);
        assertEquals("Medium", level2);

        // Test high risk level
        String level3 = HealthAssessmentService.determineRiskLevel(75.0);
        assertEquals("High", level3);
    }

    @Test
    void testCalculateBmiWithInvalidHeight() {
        // Test with zero height should throw exception
        assertThrows(IllegalArgumentException.class, () -> {
            HealthAssessmentService.calculateBmi(70.0, 0);
        });
    }
}
