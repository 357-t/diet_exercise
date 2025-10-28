package com.xslx.diet_exercise.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Recipes;
import com.xslx.diet_exercise.service.RecipesService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/management/recipes")
public class RecipesManagementController {

    @Autowired
    private RecipesService recipesService;

    /**
     * 获取食谱详情
     */
    @GetMapping("/{id}")
    public Result<Recipes> getRecipesDetail(@PathVariable Long id) {
        Recipes recipes = recipesService.getById(id);
        if (recipes == null) {
            return Result.fail("食谱不存在");
        }
        return Result.success(recipes);
    }

    /**
     * 食谱分页列表（管理端显示所有）
     */
    @GetMapping("/list")
    public Result<IPage<Recipes>> getRecipesPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String difficulty,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) BigDecimal minCalories,
            @RequestParam(required = false) BigDecimal maxCalories) {

        Page<Recipes> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Recipes> queryWrapper = new LambdaQueryWrapper<>();

        if (name != null && !name.trim().isEmpty()) {
            queryWrapper.like(Recipes::getName, name);
        }
        if (category != null && !category.trim().isEmpty()) {
            queryWrapper.eq(Recipes::getCategory, category);
        }
        if (difficulty != null && !difficulty.trim().isEmpty()) {
            queryWrapper.eq(Recipes::getDifficulty, difficulty);
        }
        if (status != null) {
            queryWrapper.eq(Recipes::getStatus, status);
        }
        if (minCalories != null) {
            queryWrapper.ge(Recipes::getCalories, minCalories);
        }
        if (maxCalories != null) {
            queryWrapper.le(Recipes::getCalories, maxCalories);
        }

        queryWrapper.orderByDesc(Recipes::getCreatedAt);
        IPage<Recipes> result = recipesService.page(page, queryWrapper);
        return Result.success(result);
    }

    /**
     * 新增食谱
     */
    @PostMapping
    public Result<Recipes> createRecipes(@Validated @RequestBody Recipes recipes) {
        try {
            recipes.setId(null);
            recipes.setCreatedAt(new Date());
            if (recipes.getStatus() == null) {
                recipes.setStatus(1); // 默认启用
            }
            
            boolean success = recipesService.save(recipes);
            if (success) {
                log.info("新增食谱成功: {}", recipes.getName());
                return Result.success(recipes);
            } else {
                return Result.fail("新增食谱失败");
            }
        } catch (Exception e) {
            log.error("新增食谱异常: {}", e.getMessage());
            return Result.error("新增食谱异常: " + e.getMessage());
        }
    }

    /**
     * 修改食谱
     */
    @PutMapping
    public Result<Recipes> updateRecipes(@Validated @RequestBody Recipes recipes) {
        try {
            if (recipes.getId() == null) {
                return Result.fail("食谱ID不能为空");
            }
            
            Recipes existingRecipes = recipesService.getById(recipes.getId());
            if (existingRecipes == null) {
                return Result.fail("食谱不存在");
            }
            
            boolean success = recipesService.updateById(recipes);
            if (success) {
                log.info("修改食谱成功: {}", recipes.getId());
                return Result.success(recipes);
            } else {
                return Result.fail("修改食谱失败");
            }
        } catch (Exception e) {
            log.error("修改食谱异常: {}", e.getMessage());
            return Result.error("修改食谱异常: " + e.getMessage());
        }
    }

    /**
     * 删除食谱
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteRecipes(@PathVariable Long id) {
        try {
            boolean success = recipesService.removeById(id);
            if (success) {
                log.info("删除食谱成功: {}", id);
                return Result.success("删除成功");
            } else {
                return Result.fail("删除食谱失败");
            }
        } catch (Exception e) {
            log.error("删除食谱异常: {}", e.getMessage());
            return Result.error("删除食谱异常: " + e.getMessage());
        }
    }

    /**
     * 批量删除食谱
     */
    @DeleteMapping("/batch")
    public Result<String> batchDeleteRecipes(@RequestBody List<Long> ids) {
        try {
            if (ids == null || ids.isEmpty()) {
                return Result.fail("请选择要删除的食谱");
            }
            
            boolean success = recipesService.removeByIds(ids);
            if (success) {
                log.info("批量删除食谱成功: {}", ids);
                return Result.success("批量删除成功");
            } else {
                return Result.fail("批量删除食谱失败");
            }
        } catch (Exception e) {
            log.error("批量删除食谱异常: {}", e.getMessage());
            return Result.error("批量删除食谱异常: " + e.getMessage());
        }
    }

    /**
     * 更新食谱状态
     */
    @PutMapping("/{id}/status/{status}")
    public Result<String> updateRecipesStatus(@PathVariable Long id, @PathVariable Integer status) {
        try {
            Recipes recipes = recipesService.getById(id);
            if (recipes == null) {
                return Result.fail("食谱不存在");
            }
            
            recipes.setStatus(status);
            boolean success = recipesService.updateById(recipes);
            if (success) {
                log.info("更新食谱状态成功: {} -> {}", id, status);
                return Result.success("状态更新成功");
            } else {
                return Result.fail("状态更新失败");
            }
        } catch (Exception e) {
            log.error("更新食谱状态异常: {}", e.getMessage());
            return Result.error("更新食谱状态异常: " + e.getMessage());
        }
    }

    /**
     * 获取所有食谱分类（管理端）
     */
    @GetMapping("/categories")
    public Result<List<String>> getAllCategories() {
        // 管理端返回所有可能的分类
        List<String> categories = Arrays.asList("早餐", "午餐", "晚餐", "加餐", "健康零食", "减肥餐", "增肌餐", "素食", "低卡", "高蛋白");
        return Result.success(categories);
    }

    /**
     * 获取难度级别
     */
    @GetMapping("/difficulties")
    public Result<List<String>> getAllDifficulties() {
        List<String> difficulties = Arrays.asList("简单", "中等", "困难");
        return Result.success(difficulties);
    }

    /**
     * 搜索食谱（管理端）
     */
    @GetMapping("/search")
    public Result<IPage<Recipes>> searchRecipes(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        Page<Recipes> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Recipes> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.and(wrapper -> wrapper
                        .like(Recipes::getName, keyword)
                        .or()
                        .like(Recipes::getDescription, keyword)
                        .or()
                        .like(Recipes::getCategory, keyword));

        queryWrapper.orderByDesc(Recipes::getCreatedAt);
        IPage<Recipes> result = recipesService.page(page, queryWrapper);
        return Result.success(result);
    }
}