package com.xslx.diet_exercise.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xslx.diet_exercise.domain.ExerciseRecords;
import com.xslx.diet_exercise.service.ExerciseRecordsService;
import com.xslx.diet_exercise.mapper.ExerciseRecordsMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
* @author 27949
* @description 针对表【exercise_records】的数据库操作Service实现
* @createDate 2025-10-23 15:58:09
*/
@Service
public class ExerciseRecordsServiceImpl extends ServiceImpl<ExerciseRecordsMapper, ExerciseRecords>
    implements ExerciseRecordsService{

    @Override
    public BigDecimal getTotalCaloriesBurned(Long userId, Date startDate, Date endDate) {
        QueryWrapper<ExerciseRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId)
                   .between("record_date", startDate, endDate)
                   .select("SUM(calories_burned) as totalCalories");
        
        Map<String, Object> result = getMap(queryWrapper);
        if (result != null && result.get("totalCalories") != null) {
            return (BigDecimal) result.get("totalCalories");
        }
        return BigDecimal.ZERO;
    }

    @Override
    public Map<String, Object> getExerciseFrequency(Long userId) {
        Map<String, Object> frequencyData = new HashMap<>();
        
        // 获取最近30天的运动记录
        Calendar calendar = Calendar.getInstance();
        Date endDate = calendar.getTime();
        calendar.add(Calendar.DAY_OF_MONTH, -30);
        Date startDate = calendar.getTime();
        
        QueryWrapper<ExerciseRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId)
                   .between("record_date", startDate, endDate)
                   .select("record_date", "COUNT(*) as daily_count")
                   .groupBy("record_date")
                   .orderByAsc("record_date");
        
        List<Map<String, Object>> dailyRecords = listMaps(queryWrapper);
        
        // 计算运动频率统计
        int totalExerciseDays = dailyRecords.size();
        double averageFrequency = totalExerciseDays / 30.0;
        
        // 计算连续运动天数
        int maxConsecutiveDays = calculateMaxConsecutiveDays(dailyRecords);
        
        // 按星期分析运动习惯
        Map<String, Long> weeklyPattern = analyzeWeeklyPattern(userId, startDate, endDate);
        
        frequencyData.put("totalExerciseDays", totalExerciseDays);
        frequencyData.put("averageFrequency", Math.round(averageFrequency * 100.0) / 100.0);
        frequencyData.put("maxConsecutiveDays", maxConsecutiveDays);
        frequencyData.put("weeklyPattern", weeklyPattern);
        frequencyData.put("recentExerciseDays", dailyRecords);
        
        return frequencyData;
    }

    @Override
    public List<Map<String, Object>> getPopularExerciseTypes() {
        QueryWrapper<ExerciseRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("exercise_name", "exercise_type_id", 
                           "COUNT(*) as record_count", 
                           "SUM(duration) as total_duration",
                           "SUM(calories_burned) as total_calories")
                   .groupBy("exercise_name", "exercise_type_id")
                   .orderByDesc("record_count")
                   .last("LIMIT 10");
        
        return listMaps(queryWrapper);
    }

    @Override
    public Map<String, Object> getExerciseDurationDistribution(Long userId) {
        QueryWrapper<ExerciseRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId)
                   .select("intensity", 
                           "AVG(duration) as avg_duration",
                           "SUM(duration) as total_duration",
                           "COUNT(*) as record_count")
                   .groupBy("intensity");
        
        List<Map<String, Object>> distribution = listMaps(queryWrapper);
        
        Map<String, Object> result = new HashMap<>();
        result.put("intensityDistribution", distribution);
        
        // 计算总统计
        QueryWrapper<ExerciseRecords> totalWrapper = new QueryWrapper<>();
        totalWrapper.eq("user_id", userId)
                   .select("SUM(duration) as total_duration", 
                           "AVG(duration) as overall_avg_duration",
                           "COUNT(*) as total_records");
        
        Map<String, Object> totalStats = getMap(totalWrapper);
        result.put("totalStats", totalStats);
        
        return result;
    }

    @Override
    public List<Map<String, Object>> getMonthlyExerciseTrend(Long userId, int months) {
        Calendar calendar = Calendar.getInstance();
        Date endDate = calendar.getTime();
        calendar.add(Calendar.MONTH, -months);
        Date startDate = calendar.getTime();
        
        QueryWrapper<ExerciseRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId)
                   .between("record_date", startDate, endDate)
                   .select("DATE_FORMAT(record_date, '%Y-%m') as month",
                           "COUNT(*) as record_count",
                           "SUM(duration) as total_duration",
                           "SUM(calories_burned) as total_calories")
                   .groupBy("DATE_FORMAT(record_date, '%Y-%m')")
                   .orderByAsc("month");
        
        return listMaps(queryWrapper);
    }

    /**
     * 计算最大连续运动天数
     */
    private int calculateMaxConsecutiveDays(List<Map<String, Object>> dailyRecords) {
        if (dailyRecords.isEmpty()) {
            return 0;
        }
        
        List<LocalDate> exerciseDates = dailyRecords.stream()
                .map(record -> {
                    Date recordDate = (Date) record.get("record_date");
                    return recordDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                })
                .sorted()
                .collect(Collectors.toList());
        
        int maxConsecutive = 1;
        int currentConsecutive = 1;
        
        for (int i = 1; i < exerciseDates.size(); i++) {
            LocalDate currentDate = exerciseDates.get(i);
            LocalDate previousDate = exerciseDates.get(i - 1);
            
            if (currentDate.minusDays(1).equals(previousDate)) {
                currentConsecutive++;
                maxConsecutive = Math.max(maxConsecutive, currentConsecutive);
            } else {
                currentConsecutive = 1;
            }
        }
        
        return maxConsecutive;
    }

    /**
     * 分析每周运动模式
     */
    private Map<String, Long> analyzeWeeklyPattern(Long userId, Date startDate, Date endDate) {
        QueryWrapper<ExerciseRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId)
                   .between("record_date", startDate, endDate)
                   .select("DAYOFWEEK(record_date) as day_of_week", "COUNT(*) as count")
                   .groupBy("DAYOFWEEK(record_date)");
        
        List<Map<String, Object>> weeklyData = listMaps(queryWrapper);
        
        Map<String, Long> weeklyPattern = new LinkedHashMap<>();
        String[] daysOfWeek = {"周日", "周一", "周二", "周三", "周四", "周五", "周六"};
        
        // 初始化每周天数
        for (String day : daysOfWeek) {
            weeklyPattern.put(day, 0L);
        }
        
        // 填充实际数据
        for (Map<String, Object> data : weeklyData) {
            Integer dayOfWeek = (Integer) data.get("day_of_week");
            Long count = (Long) data.get("count");
            // MySQL的DAYOFWEEK返回1=周日, 2=周一, ..., 7=周六
            weeklyPattern.put(daysOfWeek[dayOfWeek - 1], count);
        }
        
        return weeklyPattern;
    }
}