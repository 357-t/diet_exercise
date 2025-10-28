package com.xslx.diet_exercise.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class WeightStatsDTO {
    private BigDecimal currentWeight;
    private BigDecimal goalWeight;
    private BigDecimal weightChange;
    private BigDecimal currentBMI;
    private Integer totalRecords;
    private BigDecimal averageWeight;
    private BigDecimal minWeight;
    private BigDecimal maxWeight;
    private BigDecimal avgBMI;
    private BigDecimal minBMI;
    private BigDecimal maxBMI;
}