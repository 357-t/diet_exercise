package com.xslx.diet_exercise.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * @TableName likes
 */
@TableName(value ="likes")
@Data
public class Likes implements Serializable {
    private Long id;

    private Long userId;

    private Long postId;

    private Long commentId;

    private Date createdAt;

    private static final long serialVersionUID = 1L;
}