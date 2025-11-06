package com.xslx.diet_exercise.controller;

import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.WeightRecords;
import com.xslx.diet_exercise.dto.WeightRecordsDTO;
import com.xslx.diet_exercise.dto.WeightTrendDTO;
import com.xslx.diet_exercise.service.WeightRecordsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/weight")
public class WeightRecordsController {

    private static final Logger logger = LoggerFactory.getLogger(WeightRecordsController.class);

    @Autowired
    private WeightRecordsService weightRecordsService;

    /**
     * 添加体重记录
     */
    @PostMapping("/record")
    public Result<String> addWeightRecord(@RequestHeader("userId") Long userId, 
                                         @RequestBody WeightRecordsDTO weightRecordsDTO) {
        try {
            if (weightRecordsDTO == null) {
                logger.warn("接收到空的体重记录数据");
                return Result.fail("体重记录数据不能为空");
            }

            logger.info("接收到体重记录请求，用户ID: {}", userId);

            boolean success = weightRecordsService.addWeightRecord(userId, weightRecordsDTO);
            if (success) {
                logger.info("体重记录添加成功，用户ID: {}", userId);
                return Result.success("体重记录添加成功");
            } else {
                logger.error("体重记录添加失败");
                return Result.fail("体重记录添加失败");
            }
        } catch (IllegalArgumentException e) {
            logger.warn("体重记录参数错误: {}", e.getMessage());
            return Result.fail("参数错误: " + e.getMessage());
        } catch (Exception e) {
            logger.error("体重记录异常", e);
            return Result.fail("体重记录失败: " + e.getMessage());
        }
    }

    /**
     * 获取体重趋势
     */
    @GetMapping("/trend")
    public Result<List<WeightTrendDTO>> getWeightTrend(@RequestHeader("userId") Long userId,
                                                      @RequestParam(defaultValue = "30") Integer days) {
        try {
            if (userId == null || userId <= 0) {
                return Result.fail("用户ID无效");
            }

            List<WeightTrendDTO> trendData = weightRecordsService.getWeightTrend(userId, days);
            logger.info("获取体重趋势成功，用户ID: {}, 天数: {}", userId, days);
            return Result.success(trendData);
        } catch (Exception e) {
            logger.error("获取体重趋势失败，用户ID: {}", userId, e);
            return Result.fail("获取体重趋势失败: " + e.getMessage());
        }
    }

    /**
     * 获取最新体重记录
     */
    @GetMapping("/latest")
    public Result<WeightRecords> getLatestRecord(@RequestHeader("userId") Long userId) {
        try {
            if (userId == null || userId <= 0) {
                return Result.fail("用户ID无效");
            }

            WeightRecords latestRecord = weightRecordsService.getLatestRecord(userId);
            logger.info("获取最新体重记录成功，用户ID: {}", userId);
            return Result.success(latestRecord);
        } catch (Exception e) {
            logger.error("获取最新体重记录失败，用户ID: {}", userId, e);
            return Result.fail("获取最新体重记录失败: " + e.getMessage());
        }
    }

    /**
     * 计算BMI
     */
    /**
     * 计算BMI（即时计算，不存储）
     */
    @GetMapping("/calculate-bmi")
    public Result<Object> calculateBMI(@RequestParam BigDecimal weight,
                                       @RequestParam BigDecimal height) {
        try {
            if (weight == null || height == null) {
                return Result.fail("体重和身高不能为空");
            }

            // 使用服务端的计算逻辑
            BigDecimal bmi = weightRecordsService.calculateBMI(weight, height);
            String healthStatus = weightRecordsService.getHealthStatusByBMI(bmi);

            logger.info("BMI计算成功，体重: {}, 身高: {}, BMI: {}", weight, height, bmi);
            return Result.success()
                    .add("bmi", bmi)
                    .add("healthStatus", healthStatus);
        } catch (Exception e) {
            logger.error("计算BMI异常", e);
            return Result.fail("计算BMI失败: " + e.getMessage());
        }
    }

    /**
     * 获取用户的体重记录列表
     */
    @GetMapping("/records")
    public Result<List<WeightRecords>> getWeightRecords(@RequestHeader("userId") Long userId) {
        try {
            if (userId == null || userId <= 0) {
                return Result.fail("用户ID无效");
            }

            List<WeightRecords> records = weightRecordsService.getUserRecords(userId);
            logger.info("获取体重记录列表成功，用户ID: {}, 记录数量: {}", userId, records.size());
            return Result.success(records);
        } catch (Exception e) {
            logger.error("获取体重记录列表失败，用户ID: {}", userId, e);
            return Result.fail("获取体重记录列表失败: " + e.getMessage());
        }
    }

    /**
     * 删除体重记录
     */
    @DeleteMapping("/record/{id}")
    public Result<String> deleteWeightRecord(@RequestHeader("userId") Long userId,
                                            @PathVariable Long id) {
        try {
            if (userId == null || userId <= 0) {
                return Result.fail("用户ID无效");
            }

            if (id == null || id <= 0) {
                return Result.fail("记录ID无效");
            }

            boolean success = weightRecordsService.deleteUserRecord(userId, id);
            if (success) {
                logger.info("体重记录删除成功，记录ID: {}", id);
                return Result.success("记录删除成功");
            } else {
                logger.error("体重记录删除失败");
                return Result.fail("记录删除失败，请检查记录是否存在");
            }
        } catch (Exception e) {
            logger.error("删除体重记录异常，记录ID: {}", id, e);
            return Result.fail("删除记录失败: " + e.getMessage());
        }
    }

    /**
     * 获取体重统计数据
     */
    @GetMapping("/stats")
    public Result<Object> getWeightStats(@RequestHeader("userId") Long userId) {
        try {
            if (userId == null || userId <= 0) {
                return Result.fail("用户ID无效");
            }

            Object stats = weightRecordsService.getWeightStats(userId);
            logger.info("获取体重统计数据成功，用户ID: {}", userId);
            return Result.success(stats);
        } catch (Exception e) {
            logger.error("获取体重统计数据失败，用户ID: {}", userId, e);
            return Result.fail("获取统计数据失败: " + e.getMessage());
        }
    }
}