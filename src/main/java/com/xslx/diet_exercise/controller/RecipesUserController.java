// RecipesUserController.java
package com.xslx.diet_exercise.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Recipes;
import com.xslx.diet_exercise.service.RecipesService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/user/recipes")
public class RecipesUserController {

    @Autowired
    private RecipesService recipesService;

    /**
     * 食谱详情
     */
    @GetMapping("/{id}")
    public Result<Recipes> getRecipesDetail(@PathVariable Long id) {
        Recipes recipes = recipesService.getById(id);
        if (recipes == null || recipes.getStatus() == 0) {
            return Result.fail("食谱不存在或已下架");
        }
        return Result.success(recipes);
    }

    /**
     * 食谱分页列表（只显示上架的）
     */
    @GetMapping("/list")
    public Result<IPage<Recipes>> getRecipesPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "12") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String difficulty,
            @RequestParam(required = false) BigDecimal minCalories,
            @RequestParam(required = false) BigDecimal maxCalories,
            @RequestParam(required = false) Integer maxCookingTime) {

        Page<Recipes> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Recipes> queryWrapper = new LambdaQueryWrapper<>();

        // 只查询上架的食谱
        queryWrapper.eq(Recipes::getStatus, 1);

        if (name != null && !name.trim().isEmpty()) {
            queryWrapper.like(Recipes::getName, name);
        }
        if (category != null && !category.trim().isEmpty()) {
            queryWrapper.eq(Recipes::getCategory, category);
        }
        if (difficulty != null && !difficulty.trim().isEmpty()) {
            queryWrapper.eq(Recipes::getDifficulty, difficulty);
        }
        if (minCalories != null) {
            queryWrapper.ge(Recipes::getCalories, minCalories);
        }
        if (maxCalories != null) {
            queryWrapper.le(Recipes::getCalories, maxCalories);
        }
        if (maxCookingTime != null) {
            queryWrapper.le(Recipes::getCookingTime, maxCookingTime);
        }

        queryWrapper.orderByDesc(Recipes::getCreatedAt);
        IPage<Recipes> result = recipesService.page(page, queryWrapper);
        return Result.success(result);
    }

    /**
     * 搜索食谱
     */
    @GetMapping("/search")
    public Result<IPage<Recipes>> searchRecipes(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        Page<Recipes> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Recipes> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(Recipes::getStatus, 1)
                .and(wrapper -> wrapper
                        .like(Recipes::getName, keyword)
                        .or()
                        .like(Recipes::getDescription, keyword));

        queryWrapper.orderByDesc(Recipes::getCreatedAt);
        IPage<Recipes> result = recipesService.page(page, queryWrapper);
        return Result.success(result);
    }

    /**
     * 根据分类获取食谱
     */
    @GetMapping("/category/{category}")
    public Result<List<Recipes>> getRecipesByCategory(@PathVariable String category) {
        LambdaQueryWrapper<Recipes> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Recipes::getCategory, category)
                .eq(Recipes::getStatus, 1)
                .orderByDesc(Recipes::getCreatedAt);

        List<Recipes> recipes = recipesService.list(queryWrapper);
        return Result.success(recipes);
    }

    /**
     * 获取热门食谱（按创建时间倒序）
     */
    @GetMapping("/popular")
    public Result<List<Recipes>> getPopularRecipes(@RequestParam(defaultValue = "10") Integer limit) {
        LambdaQueryWrapper<Recipes> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Recipes::getStatus, 1)
                .orderByDesc(Recipes::getCreatedAt)
                .last("LIMIT " + limit);

        List<Recipes> recipes = recipesService.list(queryWrapper);
        return Result.success(recipes);
    }

    /**
     * 获取所有食谱分类
     */
    @GetMapping("/categories")
    public Result<List<String>> getAllCategories() {
        // 返回固定的分类枚举
        List<String> categories = Arrays.asList("早餐", "午餐", "晚餐", "加餐", "健康零食");
        return Result.success(categories);
    }

    /**
     * 获取所有标签
     */
    @GetMapping("/tags")
    public Result<List<String>> getAllTags() {
        // 返回常用的标签
        List<String> tags = Arrays.asList("低卡", "高蛋白", "素食", "快速", "健康", "减脂");
        return Result.success(tags);
    }
}