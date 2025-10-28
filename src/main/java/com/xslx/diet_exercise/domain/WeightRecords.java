package com.xslx.diet_exercise.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * @TableName weight_records
 */
@TableName(value ="weight_records")
@Data
public class WeightRecords implements Serializable {
    private Long id;

    private Long userId;

    private BigDecimal weight;

    private BigDecimal bmi;

    private BigDecimal bodyFatPercentage;

    private BigDecimal muscleMass;

    private Date recordDate;

    private String notes;

    private Date createdAt;

    private static final long serialVersionUID = 1L;
}