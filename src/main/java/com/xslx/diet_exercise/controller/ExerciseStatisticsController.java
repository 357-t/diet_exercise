package com.xslx.diet_exercise.controller;

import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.service.ExerciseRecordsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/statistics")
public class ExerciseStatisticsController {
    
    @Autowired
    private ExerciseRecordsService exerciseRecordsService;
    
    // 用户运动统计
    @GetMapping("/user/{userId}")
    public Result<Map<String, Object>> getUserStatistics(@PathVariable Long userId) {
        Map<String, Object> statistics = new HashMap<>();
        
        // 计算最近30天的总消耗热量
        Calendar calendar = Calendar.getInstance();
        Date endDate = calendar.getTime();
        calendar.add(Calendar.DAY_OF_MONTH, -30);
        Date startDate = calendar.getTime();
        
        // 总消耗热量
        statistics.put("totalCaloriesBurned", 
            exerciseRecordsService.getTotalCaloriesBurned(userId, startDate, endDate));
        
        // 运动频率分析
        statistics.put("exerciseFrequency", 
            exerciseRecordsService.getExerciseFrequency(userId));
        
        // 运动时长分布
        statistics.put("durationDistribution", 
            exerciseRecordsService.getExerciseDurationDistribution(userId));
        
        // 月度趋势（最近6个月）
        statistics.put("monthlyTrend", 
            exerciseRecordsService.getMonthlyExerciseTrend(userId, 6));
        
        return Result.success(statistics);
    }
    
    // 习惯分析
    @GetMapping("/habits/{userId}")
    public Result<Map<String, Object>> getUserHabits(@PathVariable Long userId) {
        Map<String, Object> habits = new HashMap<>();
        
        // 获取运动频率数据
        Map<String, Object> frequencyData = exerciseRecordsService.getExerciseFrequency(userId);
        
        // 分析习惯模式
        habits.put("frequency", frequencyData);
        
        // 分析最佳运动时间（需要额外实现）
        habits.put("preferredTime", analyzePreferredTime(userId));
        
        // 分析运动强度偏好
        habits.put("intensityPreference", analyzeIntensityPreference(userId));
        
        return Result.success(habits);
    }
    
    // 获取热门运动类型（管理端使用）
    @GetMapping("/popular-exercises")
    public Result<List<Map<String, Object>>> getPopularExercises() {
        return Result.success(exerciseRecordsService.getPopularExerciseTypes());
    }
    
    // 分析偏好运动时间（示例方法，需要根据实际需求实现）
    private Map<String, Object> analyzePreferredTime(Long userId) {
        Map<String, Object> timeAnalysis = new HashMap<>();
        // TODO: 实现分析用户偏好的运动时间段的逻辑
        timeAnalysis.put("morning", 0);
        timeAnalysis.put("afternoon", 0);
        timeAnalysis.put("evening", 0);
        return timeAnalysis;
    }
    
    // 分析运动强度偏好（示例方法，需要根据实际需求实现）
    private Map<String, Object> analyzeIntensityPreference(Long userId) {
        Map<String, Object> intensityAnalysis = new HashMap<>();
        // TODO: 实现分析用户偏好的运动强度的逻辑
        intensityAnalysis.put("low", 0);
        intensityAnalysis.put("medium", 0);
        intensityAnalysis.put("high", 0);
        return intensityAnalysis;
    }
}