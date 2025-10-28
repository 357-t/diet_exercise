package com.xslx.diet_exercise.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * @TableName posts
 */
@TableName(value ="posts")
@Data
public class Posts implements Serializable {
    private Long id;
    private String userName;
    private Long userId;

    private String title;

    private String content;

    private Object category;

    private String images;

    private Integer likesCount;

    private Integer commentsCount;

    private Integer viewsCount;

    private Date createdAt;

    private Date updatedAt;

    private Integer status;

    private static final long serialVersionUID = 1L;
}