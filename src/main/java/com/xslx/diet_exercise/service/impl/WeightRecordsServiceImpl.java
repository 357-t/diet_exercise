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
    public BigDecimal calculateBMI(BigDecimal weight, BigDecimal height) {
        if (weight == null || height == null || height.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return weight.divide(height.multiply(height), 2, RoundingMode.HALF_UP);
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
    // 在 addWeightRecord 方法中添加数据验证
    @Override
    public boolean addWeightRecord(Long userId, WeightRecordsDTO weightRecordsDTO) {
        if (weightRecordsDTO.getWeight() == null) {
            throw new IllegalArgumentException("体重不能为空");
        }

        WeightRecords weightRecord = new WeightRecords();
        BeanUtils.copyProperties(weightRecordsDTO, weightRecord);
        weightRecord.setUserId(userId);

        if (weightRecord.getRecordDate() == null) {
            weightRecord.setRecordDate(LocalDate.now());
        }

        return this.save(weightRecord);
    }

    // 在 getWeightStats 方法中改进统计逻辑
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
                stats.put("goalWeight", new BigDecimal("65.0"));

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
            }
        }

        return stats;
    }
}