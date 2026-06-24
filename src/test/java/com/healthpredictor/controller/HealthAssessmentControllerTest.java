package com.healthpredictor.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthpredictor.dto.AssessmentRequest;
import com.healthpredictor.dto.RegisterRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for HealthAssessmentController
 * 
 * Tests the REST API endpoints for health assessments
 * 
 * @author HealthPredictor Team
 * @version 1.0
 */
@SpringBootTest
@AutoConfigureMockMvc
class HealthAssessmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private com.healthpredictor.service.UserService userService;

    @BeforeEach
    void setUp() {
        // Register a test user before each test
        try {
            RegisterRequest registerRequest = new RegisterRequest();
            registerRequest.setUsername("testuser");
            registerRequest.setPassword("password123");
            registerRequest.setEmail("testuser@test.com");
            registerRequest.setFirstName("Test");
            registerRequest.setLastName("User");
            userService.registerUser(registerRequest);
        } catch (RuntimeException e) {
            // User already exists, that's fine
        }
    }

    @Test
    @WithMockUser(username = "testuser")
    void testCreateAssessment() throws Exception {
        // Create test assessment request
        AssessmentRequest request = new AssessmentRequest();
        request.setAge(30);
        request.setWeight(70.0);
        request.setHeight(1.75);
        request.setSystolicBp(120);
        request.setDiastolicBp(80);
        request.setGlucoseLevel(95.0);
        request.setCholesterolLevel(180.0);

        // Test with valid data
        mockMvc.perform(post("/api/assessments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.riskScore").exists())
                .andExpect(jsonPath("$.riskLevel").exists());
    }

    @Test
    @WithMockUser(username = "testuser")
    void testCreateAssessmentWithInvalidData() throws Exception {
        // Create test assessment request with invalid data
        AssessmentRequest request = new AssessmentRequest();
        request.setAge(200); // Invalid age
        request.setWeight(70.0);
        request.setHeight(1.75);
        request.setSystolicBp(120);
        request.setDiastolicBp(80);

        // Test with invalid data should return bad request
        mockMvc.perform(post("/api/assessments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}
