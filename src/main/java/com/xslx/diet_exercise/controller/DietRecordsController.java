// DietRecordsController.java
package com.xslx.diet_exercise.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.DietRecords;
import com.xslx.diet_exercise.service.DietRecordsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Date;
import java.util.List;

@Slf4j
@Validated
@RestController
@RequestMapping("/api/diet")
public class DietRecordsController {

    @Autowired
    private DietRecordsService dietRecordsService;

    /**
     * 添加饮食记录
     */
    @PostMapping("/record")
    public Result<DietRecords> addDietRecord(@Valid @RequestBody DietRecords dietRecord) {
        try {
            // 设置创建时间和更新时间
            Date now = new Date();
            dietRecord.setCreatedAt(now);
            dietRecord.setUpdatedAt(now);
            
            // 保存饮食记录
            boolean success = dietRecordsService.save(dietRecord);
            if (success) {
                log.info("用户 {} 添加饮食记录成功，食物名称: {}", dietRecord.getUserId(), dietRecord.getFoodName());
                return Result.success(dietRecord);
            } else {
                return Result.fail("添加饮食记录失败");
            }
        } catch (Exception e) {
            log.error("添加饮食记录异常: {}", e.getMessage());
            return Result.error("系统异常，添加失败");
        }
    }
// 在 DietRecordsController.java 中添加这个方法
    /**
     * 获取单个饮食记录
     */
    @GetMapping("/record/{id}")
    public Result<DietRecords> getDietRecord(@PathVariable Long id) {
        try {
            DietRecords record = dietRecordsService.getById(id);
            if (record == null) {
                return Result.fail("记录不存在");
            }
            return Result.success(record);
        } catch (Exception e) {
            log.error("获取饮食记录异常: {}", e.getMessage());
            return Result.error("系统异常，获取失败");
        }
    }
    /**
     * 更新饮食记录
     */
    @PutMapping("/record/{id}")
    public Result<DietRecords> updateDietRecord(@PathVariable Long id, @Valid @RequestBody DietRecords dietRecord) {
        try {
            dietRecord.setId(id);
            dietRecord.setUpdatedAt(new Date());
            
            boolean success = dietRecordsService.updateById(dietRecord);
            if (success) {
                log.info("更新饮食记录成功，记录ID: {}", id);
                return Result.success(dietRecord);
            } else {
                return Result.fail("更新饮食记录失败");
            }
        } catch (Exception e) {
            log.error("更新饮食记录异常: {}", e.getMessage());
            return Result.error("系统异常，更新失败");
        }
    }

    /**
     * 删除饮食记录
     */
    @DeleteMapping("/record/{id}")
    public Result<String> deleteDietRecord(@PathVariable Long id) {
        try {
            boolean success = dietRecordsService.removeById(id);
            if (success) {
                log.info("删除饮食记录成功，记录ID: {}", id);
                return Result.success("删除成功");
            } else {
                return Result.fail("删除饮食记录失败");
            }
        } catch (Exception e) {
            log.error("删除饮食记录异常: {}", e.getMessage());
            return Result.error("系统异常，删除失败");
        }
    }

    /**
     * 获取用户的饮食记录列表
     */
    /**
     * 获取用户的饮食记录列表
     */
    @GetMapping("/records/{userId}")
    public Result<List<DietRecords>> getUserDietRecords(@PathVariable Long userId) {
        try {
            // 使用MyBatis Plus的查询条件构造器
            QueryWrapper<DietRecords> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("user_id", userId)
                    .orderByDesc("record_date", "record_time");
            List<DietRecords> records = dietRecordsService.list(queryWrapper);
            return Result.success(records);
        } catch (Exception e) {
            log.error("获取饮食记录列表异常: {}", e.getMessage());
            return Result.error("系统异常，获取失败");
        }
    }
}