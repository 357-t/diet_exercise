package com.xslx.diet_exercise.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("recipes")
public class Recipes {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String description;

    // JSON字段存储为String
    private String ingredients;
    private String steps;
    private String tags;

    private BigDecimal calories;
    private BigDecimal protein;
    private BigDecimal carbs;
    private BigDecimal fat;
    private Integer cookingTime;
    private String difficulty;
    private String imageUrl;
    private String category;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    private Integer status;
}








//package com.xslx.diet_exercise.domain;
//
//import com.baomidou.mybatisplus.annotation.*;
//import lombok.Data;
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//
//@Data
//@TableName("recipes")
//public class Recipes {
//    @TableId(type = IdType.AUTO)
//    private Long id;
//    private String name;
//    private String description;
//
//    // JSON字段存储为String
//    private String ingredients;
//    private String steps;
//    private String tags;
//
//    private BigDecimal calories;
//    private BigDecimal protein;
//    private BigDecimal carbs;
//    private BigDecimal fat;
//    private Integer cookingTime;
//    private String difficulty;
//    private String imageUrl;
//    private String category;
//
//    @TableField(fill = FieldFill.INSERT)
//    private LocalDateTime createdAt;
//    private Integer status;
//}