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
 * @TableName exercise_records
 */
@TableName(value ="exercise_records")
@Data
public class ExerciseRecords implements Serializable {
    private Long id;

    private Long userId;

    private String exerciseName;

    private Long exerciseTypeId;

    private BigDecimal caloriesBurned;

    private Integer duration;

    private String intensity; // 对应数据库的 ENUM('低强度', '中等强度', '高强度')

    private Date recordDate;

    private Date recordTime;

    private String notes;

    private Date createdAt;

    private Date updatedAt;

    private static final long serialVersionUID = 1L;
}