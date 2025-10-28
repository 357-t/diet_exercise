package com.xslx.diet_exercise.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * @TableName system_settings
 */
@TableName(value ="system_settings")
@Data
public class SystemSettings implements Serializable {
    private Long id;

    private String settingKey;

    private String settingValue;

    private String description;

    private Date createdAt;

    private Date updatedAt;

    private static final long serialVersionUID = 1L;
}