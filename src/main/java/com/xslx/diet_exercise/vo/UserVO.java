package com.xslx.diet_exercise.vo;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class UserVO {
    private Long id;
    private String username;
    private String phone;
    private String email;
    private Integer gender;
    private Date birthDate;
    private BigDecimal height;
    private String avatarUrl;
    private String bio;
    private Date createdAt;
    private Integer isAdmin;
}