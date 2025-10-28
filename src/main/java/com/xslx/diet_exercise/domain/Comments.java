package com.xslx.diet_exercise.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * @TableName comments
 */
@TableName(value ="comments")
@Data
public class Comments implements Serializable {
    private Long id;
    private String userName;
    private Long postId;

    private Long userId;

    private Long parentId;

    private String content;

    private Integer likesCount;

    private Date createdAt;

    private Date updatedAt;

    private Integer status;

    private static final long serialVersionUID = 1L;
}