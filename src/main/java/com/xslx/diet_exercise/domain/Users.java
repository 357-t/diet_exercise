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
 * @TableName users
 */
@TableName(value ="users")
@Data
public class Users implements Serializable {
    private Long id;

    private String username;

    private String password;

    private String phone;

    private String email;

    private Integer gender;

    private Date birthDate;

    private BigDecimal height;

    private String avatarUrl;

    private String bio;

    private Date createdAt;

    private Date updatedAt;

    private Integer status;

    private Integer isAdmin;

    private static final long serialVersionUID = 1L;
}