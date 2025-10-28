package com.xslx.diet_exercise.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.ExerciseTypes;
import com.xslx.diet_exercise.service.ExerciseTypesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// 运动类型相关接口
@RestController
@RequestMapping("/api/exercise-types")
public class ExerciseTypesController {
    
    @Autowired
    private ExerciseTypesService exerciseTypesService;
    
    // 获取所有运动类型（用户端）
    @GetMapping
    public Result<List<ExerciseTypes>> getAllTypes() {
        return Result.success(exerciseTypesService.list());
    }
    
    // 根据分类筛选运动类型
    @GetMapping("/category/{category}")
    public Result<List<ExerciseTypes>> getByCategory(@PathVariable String category) {
        QueryWrapper<ExerciseTypes> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("category", category);
        return Result.success(exerciseTypesService.list(queryWrapper));
    }
}