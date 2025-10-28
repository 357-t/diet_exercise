package com.xslx.diet_exercise.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class WeightRecordsDTO {
    private BigDecimal weight;
    private BigDecimal bmi;
    private BigDecimal bodyFatPercentage;
    private BigDecimal muscleMass;
    private LocalDate recordDate;
    private String notes;
}