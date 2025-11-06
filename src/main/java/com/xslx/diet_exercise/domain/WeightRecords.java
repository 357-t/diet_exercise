package com.xslx.diet_exercise.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("weight_records")
public class WeightRecords {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private BigDecimal weight;
    private BigDecimal height; // 新增身高字段
    private BigDecimal bmi;    // 数据库自动计算
    private BigDecimal bodyFatPercentage;
    private BigDecimal muscleMass;
    private LocalDate recordDate;
    private String notes;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}