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
 * @TableName diet_records
 */
@TableName(value ="diet_records")
@Data
public class DietRecords implements Serializable {
    private Long id;

    private Long userId;

    private String foodName;

    private Long foodId;

    private BigDecimal calories;

    private BigDecimal protein;

    private BigDecimal carbs;

    private BigDecimal fat;

    private Object mealType;

    private String portion;

    private BigDecimal quantity;

    private String unit;

    private Date recordDate;

    private Date recordTime;

    private String notes;

    private Date createdAt;

    private Date updatedAt;

    private static final long serialVersionUID = 1L;
}