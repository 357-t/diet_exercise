package com.xslx.diet_exercise.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * @TableName notifications
 */
@TableName(value ="notifications")
@Data
public class Notifications implements Serializable {
    private Long id;

    private Long userId;

    private String title;

    private String content;

    private Object type;

    private Integer isRead;

    private Long relatedId;

    private String relatedType;

    private Date createdAt;

    private static final long serialVersionUID = 1L;
}