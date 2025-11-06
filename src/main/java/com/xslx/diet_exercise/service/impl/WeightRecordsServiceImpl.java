package com.xslx.diet_exercise.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xslx.diet_exercise.domain.WeightRecords;
import com.xslx.diet_exercise.dto.WeightRecordsDTO;
import com.xslx.diet_exercise.dto.WeightTrendDTO;
import com.xslx.diet_exercise.mapper.WeightRecordsMapper;
import com.xslx.diet_exercise.service.WeightRecordsService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class WeightRecordsServiceImpl extends ServiceImpl<WeightRecordsMapper, WeightRecords>
    implements WeightRecordsService {

//    @Override
//    public boolean addWeightRecord(Long userId, WeightRecordsDTO weightRecordsDTO) {
//        if (weightRecordsDTO.getWeight() == null) {
//            throw new IllegalArgumentException("体重不能为空");
//        }
//
//        if (weightRecordsDTO.getHeight() == null) {
//            throw new IllegalArgumentException("身高不能为空");
//        }
//
//        WeightRecords weightRecord = new WeightRecords();
//        BeanUtils.copyProperties(weightRecordsDTO, weightRecord);
//        weightRecord.setUserId(userId);
//
//        // BMI由数据库自动计算，这里不需要处理
//
//        if (weightRecord.getRecordDate() == null) {
//            weightRecord.setRecordDate(LocalDate.now());
//        }
//
//        return this.save(weightRecord);
//    }

    @Override
    public boolean addWeightRecord(Long userId, WeightRecordsDTO weightRecordsDTO) {
        if (weightRecordsDTO.getWeight() == null) {
            throw new IllegalArgumentException("体重不能为空");
        }

        // 如果身高为空，设置默认身高1.70米
        if (weightRecordsDTO.getHeight() == null) {
            weightRecordsDTO.setHeight(new BigDecimal("1.70"));
        }

        WeightRecords weightRecord = new WeightRecords();
        BeanUtils.copyProperties(weightRecordsDTO, weightRecord);
        weightRecord.setUserId(userId);

        // BMI由数据库自动计算，这里不需要处理

        if (weightRecord.getRecordDate() == null) {
            weightRecord.setRecordDate(LocalDate.now());
        }

        return this.save(weightRecord);
    }
    // 移除原有的calculateBMI方法，因为数据库已经处理了
// 或者保留用于其他需要即时计算的场景
    @Override
    public BigDecimal calculateBMI(BigDecimal weight, BigDecimal height) {
        // 这个方法现在只用于即时计算，不用于存储
        if (weight == null || height == null || height.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return weight.divide(height.multiply(height), 2, RoundingMode.HALF_UP);
    }

    @Override
    public List<WeightTrendDTO> getWeightTrend(Long userId, Integer days) {
        LocalDate startDate = LocalDate.now().minusDays(days);
        
        LambdaQueryWrapper<WeightRecords> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WeightRecords::getUserId, userId)
               .ge(WeightRecords::getRecordDate, startDate)
               .orderByAsc(WeightRecords::getRecordDate);
        
        List<WeightRecords> records = this.list(wrapper);
        
        return records.stream().map(record -> {
            WeightTrendDTO trendDTO = new WeightTrendDTO();
            trendDTO.setRecordDate(record.getRecordDate());
            trendDTO.setWeight(record.getWeight());
            trendDTO.setBmi(record.getBmi());
            trendDTO.setHealthStatus(getHealthStatusByBMI(record.getBmi()));
            return trendDTO;
        }).collect(Collectors.toList());
    }

    @Override
    public WeightRecords getLatestRecord(Long userId) {
        LambdaQueryWrapper<WeightRecords> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WeightRecords::getUserId, userId)
               .orderByDesc(WeightRecords::getRecordDate)
               .last("LIMIT 1");
        return this.getOne(wrapper);
    }



    @Override
    public String getHealthStatusByBMI(BigDecimal bmi) {
        if (bmi == null) return "未知";
        
        double bmiValue = bmi.doubleValue();
        if (bmiValue < 18.5) return "偏瘦";
        else if (bmiValue < 24) return "正常";
        else if (bmiValue < 28) return "超重";
        else return "肥胖";
    }

    @Override
    public boolean deleteUserRecord(Long userId, Long recordId) {
        LambdaQueryWrapper<WeightRecords> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WeightRecords::getId, recordId)
               .eq(WeightRecords::getUserId, userId);
        return this.remove(wrapper);
    }

    @Override
    public List<WeightRecords> getUserRecords(Long userId) {
        LambdaQueryWrapper<WeightRecords> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WeightRecords::getUserId, userId)
               .orderByDesc(WeightRecords::getRecordDate);
        return this.list(wrapper);
    }

    @Override
    public Object getWeightStats(Long userId) {
        Map<String, Object> stats = new HashMap<>();

        LambdaQueryWrapper<WeightRecords> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WeightRecords::getUserId, userId);

        List<WeightRecords> records = this.list(wrapper);
        int totalRecords = records.size();
        stats.put("totalRecords", totalRecords);

        if (totalRecords > 0) {
            // 最新记录
            WeightRecords latestRecord = getLatestRecord(userId);
            if (latestRecord != null) {
                stats.put("currentWeight", latestRecord.getWeight());
                stats.put("currentBMI", latestRecord.getBmi());
                // 目标体重可以从用户配置表获取，这里暂时使用固定逻辑
                stats.put("goalWeight", calculateGoalWeight(latestRecord.getWeight(), latestRecord.getBmi()));

                // 计算体重变化（与最早记录比较）
                WeightRecords firstRecord = records.stream()
                        .min(Comparator.comparing(WeightRecords::getRecordDate))
                        .orElse(null);

                if (firstRecord != null && !firstRecord.getId().equals(latestRecord.getId())) {
                    BigDecimal weightChange = latestRecord.getWeight().subtract(firstRecord.getWeight());
                    stats.put("weightChange", weightChange);
                } else {
                    stats.put("weightChange", BigDecimal.ZERO);
                }

                // 计算平均体重、最大最小体重等
                BigDecimal avgWeight = records.stream()
                        .map(WeightRecords::getWeight)
                        .reduce(BigDecimal.ZERO, BigDecimal::add)
                        .divide(BigDecimal.valueOf(totalRecords), 2, RoundingMode.HALF_UP);
                stats.put("averageWeight", avgWeight);

                BigDecimal maxWeight = records.stream()
                        .map(WeightRecords::getWeight)
                        .max(BigDecimal::compareTo)
                        .orElse(BigDecimal.ZERO);
                stats.put("maxWeight", maxWeight);

                BigDecimal minWeight = records.stream()
                        .map(WeightRecords::getWeight)
                        .min(BigDecimal::compareTo)
                        .orElse(BigDecimal.ZERO);
                stats.put("minWeight", minWeight);

                // BMI统计
                if (records.stream().anyMatch(r -> r.getBmi() != null)) {
                    BigDecimal avgBMI = records.stream()
                            .map(WeightRecords::getBmi)
                            .filter(bmi -> bmi != null)
                            .reduce(BigDecimal.ZERO, BigDecimal::add)
                            .divide(BigDecimal.valueOf(records.stream().filter(r -> r.getBmi() != null).count()), 2, RoundingMode.HALF_UP);
                    stats.put("avgBMI", avgBMI);

                    BigDecimal maxBMI = records.stream()
                            .map(WeightRecords::getBmi)
                            .filter(bmi -> bmi != null)
                            .max(BigDecimal::compareTo)
                            .orElse(BigDecimal.ZERO);
                    stats.put("maxBMI", maxBMI);

                    BigDecimal minBMI = records.stream()
                            .map(WeightRecords::getBmi)
                            .filter(bmi -> bmi != null)
                            .min(BigDecimal::compareTo)
                            .orElse(BigDecimal.ZERO);
                    stats.put("minBMI", minBMI);
                }
            }
        }

        return stats;
    }

    /**
     * 根据当前体重和BMI计算目标体重
     */
    private BigDecimal calculateGoalWeight(BigDecimal currentWeight, BigDecimal currentBMI) {
        if (currentBMI == null) {
            return currentWeight.multiply(new BigDecimal("0.9")); // 默认减重10%
        }
        
        double bmi = currentBMI.doubleValue();
        if (bmi < 18.5) {
            // 偏瘦，目标增加体重到BMI 20
            return currentWeight.multiply(new BigDecimal("1.08"));
        } else if (bmi > 24) {
            // 超重或肥胖，目标减重到BMI 22
            return currentWeight.multiply(new BigDecimal("0.92"));
        } else {
            // 正常体重，保持当前体重
            return currentWeight;
        }
    }

}