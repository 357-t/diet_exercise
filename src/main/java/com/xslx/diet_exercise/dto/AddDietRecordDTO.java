// AddDietRecordDTO.java
package com.xslx.diet_exercise.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class AddDietRecordDTO {
    
    @NotNull(message = "用户ID不能为空")
    private Long userId;
    
    @NotBlank(message = "食物名称不能为空")
    private String foodName;
    
    private Long foodId;
    
    @NotNull(message = "热量不能为空")
    private BigDecimal calories;
    
    private BigDecimal protein;
    
    private BigDecimal carbs;
    
    private BigDecimal fat;
    
    @NotNull(message = "用餐类型不能为空")
    private Object mealType;
    
    private String portion;
    
    @NotNull(message = "数量不能为空")
    private BigDecimal quantity;
    
    private String unit;
    
    @NotNull(message = "记录日期不能为空")
    private Date recordDate;
    
    private Date recordTime;
    
    private String notes;
}