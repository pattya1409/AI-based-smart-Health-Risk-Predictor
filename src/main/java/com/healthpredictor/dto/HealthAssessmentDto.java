package com.healthpredictor.dto;

import java.time.LocalDate;

public class HealthAssessmentDto {

    private Long id;
    private Long userId;
    private Integer age;
    private Double weight;
    private Double height;
    private Double bmi;
    private Integer systolicBp;
    private Integer diastolicBp;
    private Double glucoseLevel;
    private Double cholesterolLevel;
    private Double riskScore;
    private String riskLevel;
    private LocalDate assessmentDate;

    public HealthAssessmentDto() {}

    public HealthAssessmentDto(Long id, Long userId, Integer age, Double weight, Double height,
                                Double bmi, Integer systolicBp, Integer diastolicBp,
                                Double glucoseLevel, Double cholesterolLevel,
                                Double riskScore, String riskLevel, LocalDate assessmentDate) {
        this.id = id;
        this.userId = userId;
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.bmi = bmi;
        this.systolicBp = systolicBp;
        this.diastolicBp = diastolicBp;
        this.glucoseLevel = glucoseLevel;
        this.cholesterolLevel = cholesterolLevel;
        this.riskScore = riskScore;
        this.riskLevel = riskLevel;
        this.assessmentDate = assessmentDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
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
}
