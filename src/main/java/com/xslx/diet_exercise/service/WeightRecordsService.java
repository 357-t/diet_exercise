package com.xslx.diet_exercise.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xslx.diet_exercise.domain.WeightRecords;
import com.xslx.diet_exercise.dto.WeightRecordsDTO;
import com.xslx.diet_exercise.dto.WeightTrendDTO;

import java.math.BigDecimal;
import java.util.List;

public interface WeightRecordsService extends IService<WeightRecords> {
    
    boolean addWeightRecord(Long userId, WeightRecordsDTO weightRecordsDTO);
    
    List<WeightTrendDTO> getWeightTrend(Long userId, Integer days);
    
    WeightRecords getLatestRecord(Long userId);
    
    BigDecimal calculateBMI(BigDecimal weight, BigDecimal height);
    
    String getHealthStatusByBMI(BigDecimal bmi);
    
    Object getWeightStats(Long userId);
    
    boolean deleteUserRecord(Long userId, Long recordId);
    
    List<WeightRecords> getUserRecords(Long userId);
}