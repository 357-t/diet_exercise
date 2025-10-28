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
    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String description;

    private String ingredients;  // 改为String类型，或者使用JSON字段处理

    private String steps;        // 改为String类型

    private BigDecimal calories;

    private BigDecimal protein;

    private BigDecimal carbs;

    private BigDecimal fat;

    private Integer cookingTime;

    private String difficulty;   // 改为String类型

    private String imageUrl;

    private String category;     // 改为String类型

    private String tags;         // 改为String类型

    private Date createdAt;

    private Integer status;

    private static final long serialVersionUID = 1L;
}