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
 * @TableName exercise_types
 */
@TableName(value ="exercise_types")
@Data
public class ExerciseTypes implements Serializable {
    private Long id;
    private String name;
    private String category; // 建议改为String类型
    private BigDecimal caloriesPerMinute;
    private String description;
    private String imageUrl;
    private Date createdAt;
    private Integer status; // 0-禁用 1-启用

    // 移除了difficulty和recommended_duration字段

    private static final long serialVersionUID = 1L;
}