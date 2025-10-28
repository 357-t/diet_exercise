package com.xslx.diet_exercise.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.ExerciseRecords;
import com.xslx.diet_exercise.service.ExerciseRecordsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/exercise-records")
public class ExerciseRecordsController {
    
    @Autowired
    private ExerciseRecordsService exerciseRecordsService;
    
    // 添加运动记录
    @PostMapping
    public Result<ExerciseRecords> addRecord(@RequestBody ExerciseRecords record) {
        record.setCreatedAt(new Date());
        record.setUpdatedAt(new Date());
        exerciseRecordsService.save(record);
        return Result.success(record);
    }
    
    // 根据用户ID获取运动记录
    @GetMapping("/user/{userId}")
    public Result<List<ExerciseRecords>> getByUserId(@PathVariable Long userId) {
        QueryWrapper<ExerciseRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId)
                   .orderByDesc("record_date", "record_time");
        return Result.success(exerciseRecordsService.list(queryWrapper));
    }
    
    // 更新运动记录
    @PutMapping
    public Result<ExerciseRecords> updateRecord(@RequestBody ExerciseRecords record) {
        record.setUpdatedAt(new Date());
        exerciseRecordsService.updateById(record);
        return Result.success(record);
    }
    
    // 删除运动记录
    @DeleteMapping("/{id}")
    public Result<String> deleteRecord(@PathVariable Long id) {
        exerciseRecordsService.removeById(id);
        return Result.success("删除成功");
    }
}