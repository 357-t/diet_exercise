// FoodLibraryUserController.java
package com.xslx.diet_exercise.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.FoodLibrary;
import com.xslx.diet_exercise.service.FoodLibraryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/user/food-library")
public class FoodLibraryUserController {

    @Autowired
    private FoodLibraryService foodLibraryService;

    /**
     * 食物详情
     */
    @GetMapping("/{id}")
    public Result<FoodLibrary> getFoodDetail(@PathVariable Long id) {
        FoodLibrary foodLibrary = foodLibraryService.getById(id);
        if (foodLibrary == null || foodLibrary.getStatus() == 0) {
            return Result.fail("食物不存在或已禁用");
        }
        return Result.success(foodLibrary);
    }

    /**
     * 食物分页列表（只显示启用的）
     */
    @GetMapping("/list")
    public Result<IPage<FoodLibrary>> getFoodPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "12") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minCalories,
            @RequestParam(required = false) BigDecimal maxCalories) {

        Page<FoodLibrary> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<FoodLibrary> queryWrapper = new LambdaQueryWrapper<>();

        // 只查询启用的食物
        queryWrapper.eq(FoodLibrary::getStatus, 1);

        if (name != null && !name.trim().isEmpty()) {
            queryWrapper.like(FoodLibrary::getName, name);
        }
        if (category != null && !category.trim().isEmpty()) {
            queryWrapper.eq(FoodLibrary::getCategory, category);
        }
        if (minCalories != null) {
            queryWrapper.ge(FoodLibrary::getCalories, minCalories);
        }
        if (maxCalories != null) {
            queryWrapper.le(FoodLibrary::getCalories, maxCalories);
        }

        queryWrapper.orderByDesc(FoodLibrary::getUpdatedAt);
        IPage<FoodLibrary> result = foodLibraryService.page(page, queryWrapper);
        return Result.success(result);
    }

    /**
     * 搜索食物
     */
    @GetMapping("/search")
    public Result<IPage<FoodLibrary>> searchFood(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        Page<FoodLibrary> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<FoodLibrary> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(FoodLibrary::getStatus, 1)
                .and(wrapper -> wrapper
                        .like(FoodLibrary::getName, keyword)
                        .or()
                        .like(FoodLibrary::getCategory, keyword)
                        .or()
                        .like(FoodLibrary::getDescription, keyword));

        queryWrapper.orderByDesc(FoodLibrary::getUpdatedAt);
        IPage<FoodLibrary> result = foodLibraryService.page(page, queryWrapper);
        return Result.success(result);
    }

    /**
     * 根据分类获取食物
     */
    @GetMapping("/category/{category}")
    public Result<List<FoodLibrary>> getFoodByCategory(@PathVariable String category) {
        LambdaQueryWrapper<FoodLibrary> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FoodLibrary::getCategory, category)
                .eq(FoodLibrary::getStatus, 1)
                .orderByDesc(FoodLibrary::getUpdatedAt);

        List<FoodLibrary> foodList = foodLibraryService.list(queryWrapper);
        return Result.success(foodList);
    }

    /**
     * 获取所有食物分类
     */
    @GetMapping("/categories")
    public Result<List<String>> getAllCategories() {
        LambdaQueryWrapper<FoodLibrary> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(FoodLibrary::getCategory)
                .eq(FoodLibrary::getStatus, 1)
                .groupBy(FoodLibrary::getCategory);

        List<FoodLibrary> foodList = foodLibraryService.list(queryWrapper);
        List<String> categories = foodList.stream()
                .map(FoodLibrary::getCategory)
                .collect(Collectors.toList());

        return Result.success(categories);
    }

    /**
     * 高级搜索（多条件筛选）
     */
    @GetMapping("/advanced-search")
    public Result<IPage<FoodLibrary>> advancedSearch(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minCalories,
            @RequestParam(required = false) BigDecimal maxCalories,
            @RequestParam(required = false) BigDecimal minProtein,
            @RequestParam(required = false) BigDecimal maxProtein,
            @RequestParam(required = false) BigDecimal minCarbs,
            @RequestParam(required = false) BigDecimal maxCarbs,
            @RequestParam(required = false) BigDecimal minFat,
            @RequestParam(required = false) BigDecimal maxFat,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        Page<FoodLibrary> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<FoodLibrary> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(FoodLibrary::getStatus, 1);

        if (name != null && !name.trim().isEmpty()) {
            queryWrapper.like(FoodLibrary::getName, name);
        }
        if (category != null && !category.trim().isEmpty()) {
            queryWrapper.eq(FoodLibrary::getCategory, category);
        }
        if (minCalories != null) {
            queryWrapper.ge(FoodLibrary::getCalories, minCalories);
        }
        if (maxCalories != null) {
            queryWrapper.le(FoodLibrary::getCalories, maxCalories);
        }
        if (minProtein != null) {
            queryWrapper.ge(FoodLibrary::getProtein, minProtein);
        }
        if (maxProtein != null) {
            queryWrapper.le(FoodLibrary::getProtein, maxProtein);
        }
        if (minCarbs != null) {
            queryWrapper.ge(FoodLibrary::getCarbs, minCarbs);
        }
        if (maxCarbs != null) {
            queryWrapper.le(FoodLibrary::getCarbs, maxCarbs);
        }
        if (minFat != null) {
            queryWrapper.ge(FoodLibrary::getFat, minFat);
        }
        if (maxFat != null) {
            queryWrapper.le(FoodLibrary::getFat, maxFat);
        }

        queryWrapper.orderByDesc(FoodLibrary::getUpdatedAt);
        IPage<FoodLibrary> result = foodLibraryService.page(page, queryWrapper);
        return Result.success(result);
    }
}