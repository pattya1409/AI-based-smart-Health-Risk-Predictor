package com.healthpredictor.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class AssessmentRequest {

    @NotNull @Min(1) @Max(150)
    private Integer age;

    @NotNull
    private Double weight;

    @NotNull
    private Double height;

    @NotNull @Min(70) @Max(250)
    private Integer systolicBp;

    @NotNull @Min(40) @Max(150)
    private Integer diastolicBp;

    private Double glucoseLevel;
    private Double cholesterolLevel;

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
    public Double getHeight() { return height; }
    public void setHeight(Double height) { this.height = height; }
    public Integer getSystolicBp() { return systolicBp; }
    public void setSystolicBp(Integer systolicBp) { this.systolicBp = systolicBp; }
    public Integer getDiastolicBp() { return diastolicBp; }
    public void setDiastolicBp(Integer diastolicBp) { this.diastolicBp = diastolicBp; }
    public Double getGlucoseLevel() { return glucoseLevel; }
    public void setGlucoseLevel(Double glucoseLevel) { this.glucoseLevel = glucoseLevel; }
    public Double getCholesterolLevel() { return cholesterolLevel; }
    public void setCholesterolLevel(Double cholesterolLevel) { this.cholesterolLevel = cholesterolLevel; }
}
