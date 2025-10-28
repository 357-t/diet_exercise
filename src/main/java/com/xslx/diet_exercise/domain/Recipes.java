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
 * @TableName recipes
 */
@TableName(value ="recipes")
@Data
public class Recipes implements Serializable {
    private Long id;

    private String name;

    private String description;

    private Object ingredients;

    private Object steps;

    private BigDecimal calories;

    private BigDecimal protein;

    private BigDecimal carbs;

    private BigDecimal fat;

    private Integer cookingTime;

    private Object difficulty;

    private String imageUrl;

    private Object category;

    private Object tags;

    private Date createdAt;

    private Integer status;

    private static final long serialVersionUID = 1L;
}