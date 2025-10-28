package com.xslx.diet_exercise.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * @TableName goal_types
 */
@TableName(value ="goal_types")
@Data
public class GoalTypes implements Serializable {
    private Long id;

    private String name;

    private String unit;

    private String description;

    private Date createdAt;

    private static final long serialVersionUID = 1L;
}