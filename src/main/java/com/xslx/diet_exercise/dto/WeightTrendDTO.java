package com.xslx.diet_exercise.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class WeightTrendDTO {
    private LocalDate recordDate;
    private BigDecimal weight;
    private BigDecimal bmi;
    private String healthStatus;
}