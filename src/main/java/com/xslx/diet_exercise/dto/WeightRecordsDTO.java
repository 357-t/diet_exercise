package com.xslx.diet_exercise.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class WeightRecordsDTO {
    private BigDecimal weight;
    private BigDecimal height; // 新增身高字段
    private BigDecimal bmi;    // 后端不处理，数据库自动计算
    private BigDecimal bodyFatPercentage;
    private BigDecimal muscleMass;
    private LocalDate recordDate;
    private String notes;
}