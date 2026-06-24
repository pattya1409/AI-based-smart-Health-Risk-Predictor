package com.healthpredictor.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "health_assessments")
public class HealthAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    @NotNull
    @Min(1) @Max(150)
    private Integer age;

    @NotNull
    private Double weight;

    @NotNull
    private Double height;

    @NotNull
    private Double bmi;

    @NotNull
    @Column(name = "systolic_bp")
    private Integer systolicBp;

    @NotNull
    @Column(name = "diastolic_bp")
    private Integer diastolicBp;

    @Column(name = "glucose_level")
    private Double glucoseLevel;

    @Column(name = "cholesterol_level")
    private Double cholesterolLevel;

    @NotNull
    @Column(name = "risk_score")
    private Double riskScore;

    @NotNull
    @Size(max = 20)
    @Column(name = "risk_level")
    private String riskLevel;

    @Column(name = "assessment_date")
    private LocalDate assessmentDate;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (assessmentDate == null) assessmentDate = LocalDate.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
    public Double getHeight() { return height; }
    public void setHeight(Double height) { this.height = height; }
    public Double getBmi() { return bmi; }
    public void setBmi(Double bmi) { this.bmi = bmi; }
    public Integer getSystolicBp() { return systolicBp; }
    public void setSystolicBp(Integer systolicBp) { this.systolicBp = systolicBp; }
    public Integer getDiastolicBp() { return diastolicBp; }
    public void setDiastolicBp(Integer diastolicBp) { this.diastolicBp = diastolicBp; }
    public Double getGlucoseLevel() { return glucoseLevel; }
    public void setGlucoseLevel(Double glucoseLevel) { this.glucoseLevel = glucoseLevel; }
    public Double getCholesterolLevel() { return cholesterolLevel; }
    public void setCholesterolLevel(Double cholesterolLevel) { this.cholesterolLevel = cholesterolLevel; }
    public Double getRiskScore() { return riskScore; }
    public void setRiskScore(Double riskScore) { this.riskScore = riskScore; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    public LocalDate getAssessmentDate() { return assessmentDate; }
    public void setAssessmentDate(LocalDate assessmentDate) { this.assessmentDate = assessmentDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
