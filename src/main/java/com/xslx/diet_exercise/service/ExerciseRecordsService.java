package com.xslx.diet_exercise.service;

import com.xslx.diet_exercise.domain.ExerciseRecords;
import com.baomidou.mybatisplus.extension.service.IService;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
* @author 27949
* @description 针对表【exercise_records】的数据库操作Service
* @createDate 2025-10-23 15:58:09
*/
public interface ExerciseRecordsService extends IService<ExerciseRecords> {
    
    // 计算总消耗热量
    BigDecimal getTotalCaloriesBurned(Long userId, Date startDate, Date endDate);
    
    // 获取用户运动频率
    Map<String, Object> getExerciseFrequency(Long userId);
    
    // 获取热门运动类型
    List<Map<String, Object>> getPopularExerciseTypes();
    
    // 获取用户运动时长分布
    Map<String, Object> getExerciseDurationDistribution(Long userId);
    
    // 获取用户运动趋势（按月份）
    List<Map<String, Object>> getMonthlyExerciseTrend(Long userId, int months);
}