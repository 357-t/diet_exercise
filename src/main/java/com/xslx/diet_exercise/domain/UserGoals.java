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
 * @TableName user_goals
 */
@TableName(value ="user_goals")
@Data
public class UserGoals implements Serializable {
    private Long id;

    private Long userId;

    private String title;

    private Long goalTypeId;

    private BigDecimal targetValue;

    private BigDecimal currentValue;

    private Date startDate;

    private Date deadline;

    private String description;

    private BigDecimal progress;

    private Object status;

    private Date createdAt;

    private Date updatedAt;

    private static final long serialVersionUID = 1L;
}