package com.healthpredictor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for Health Risk Predictor
 * 
 * This is the entry point for the Spring Boot application.
 * It enables auto-configuration, component scanning, and other Spring Boot features.
 * 
 * @author HealthPredictor Team
 * @version 1.0
 */
@SpringBootApplication
public class HealthRiskPredictorApplication {

    public static void main(String[] args) {
        SpringApplication.run(HealthRiskPredictorApplication.class, args);
        System.out.println("========================================");
        System.out.println("Health Risk Predictor Server Started!");
        System.out.println("Server running at: http://localhost:8080");
        System.out.println("========================================");
    }
}
