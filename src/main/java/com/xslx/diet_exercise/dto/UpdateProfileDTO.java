package com.xslx.diet_exercise.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class UpdateProfileDTO {
    @NotNull(message = "用户ID不能为空")
    private Long id;

    private String phone;

    private String email;

    private Integer gender;

    private Date birthDate;

    private BigDecimal height;

    private String avatarUrl;

    private String bio;
}