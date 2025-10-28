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
 * @TableName food_library
 */
@TableName(value ="food_library")
@Data
public class FoodLibrary implements Serializable {
    private Long id;

    private String name;

    private String category;

    private BigDecimal calories;

    private BigDecimal protein;

    private BigDecimal carbs;

    private BigDecimal fat;

    private BigDecimal fiber;

    private BigDecimal sugar;

    private BigDecimal sodium;

    private String imageUrl;

    private String description;

    private Date createdAt;

    private Date updatedAt;

    private Integer status;

    private static final long serialVersionUID = 1L;
}