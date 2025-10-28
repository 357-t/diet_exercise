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

    private Object category;

    private BigDecimal caloriesPerMinute;

    private String description;

    private String imageUrl;

    private Date createdAt;

    private Integer status;

    private static final long serialVersionUID = 1L;
}