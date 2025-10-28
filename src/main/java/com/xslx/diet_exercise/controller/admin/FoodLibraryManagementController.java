package com.xslx.diet_exercise.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.FoodLibrary;
import com.xslx.diet_exercise.service.FoodLibraryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/management/food-library")
public class FoodLibraryManagementController {

    @Autowired
    private FoodLibraryService foodLibraryService;

    /**
     * 获取食物详情
     */
    @GetMapping("/{id}")
    public Result<FoodLibrary> getFoodDetail(@PathVariable Long id) {
        FoodLibrary foodLibrary = foodLibraryService.getById(id);
        if (foodLibrary == null) {
            return Result.fail("食物不存在");
        }
        return Result.success(foodLibrary);
    }

    /**
     * 食物分页列表（管理端显示所有）
     */
    @GetMapping("/list")
    public Result<IPage<FoodLibrary>> getFoodPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) BigDecimal minCalories,
            @RequestParam(required = false) BigDecimal maxCalories) {

        Page<FoodLibrary> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<FoodLibrary> queryWrapper = new LambdaQueryWrapper<>();

        if (name != null && !name.trim().isEmpty()) {
            queryWrapper.like(FoodLibrary::getName, name);
        }
        if (category != null && !category.trim().isEmpty()) {
            queryWrapper.eq(FoodLibrary::getCategory, category);
        }
        if (status != null) {
            queryWrapper.eq(FoodLibrary::getStatus, status);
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
     * 新增食物
     */
    @PostMapping
    public Result<FoodLibrary> createFood(@Validated @RequestBody FoodLibrary foodLibrary) {
        try {
            foodLibrary.setId(null);
            Date now = new Date();
            foodLibrary.setCreatedAt(now);
            foodLibrary.setUpdatedAt(now);
            if (foodLibrary.getStatus() == null) {
                foodLibrary.setStatus(1); // 默认启用
            }
            
            boolean success = foodLibraryService.save(foodLibrary);
            if (success) {
                log.info("新增食物成功: {}", foodLibrary.getName());
                return Result.success(foodLibrary);
            } else {
                return Result.fail("新增食物失败");
            }
        } catch (Exception e) {
            log.error("新增食物异常: {}", e.getMessage());
            return Result.error("新增食物异常: " + e.getMessage());
        }
    }

    /**
     * 修改食物
     */
    @PutMapping
    public Result<FoodLibrary> updateFood(@Validated @RequestBody FoodLibrary foodLibrary) {
        try {
            if (foodLibrary.getId() == null) {
                return Result.fail("食物ID不能为空");
            }
            
            FoodLibrary existingFood = foodLibraryService.getById(foodLibrary.getId());
            if (existingFood == null) {
                return Result.fail("食物不存在");
            }
            
            foodLibrary.setUpdatedAt(new Date());
            boolean success = foodLibraryService.updateById(foodLibrary);
            if (success) {
                log.info("修改食物成功: {}", foodLibrary.getId());
                return Result.success(foodLibrary);
            } else {
                return Result.fail("修改食物失败");
            }
        } catch (Exception e) {
            log.error("修改食物异常: {}", e.getMessage());
            return Result.error("修改食物异常: " + e.getMessage());
        }
    }

    /**
     * 删除食物
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteFood(@PathVariable Long id) {
        try {
            boolean success = foodLibraryService.removeById(id);
            if (success) {
                log.info("删除食物成功: {}", id);
                return Result.success("删除成功");
            } else {
                return Result.fail("删除食物失败");
            }
        } catch (Exception e) {
            log.error("删除食物异常: {}", e.getMessage());
            return Result.error("删除食物异常: " + e.getMessage());
        }
    }

    /**
     * 批量删除食物
     */
    @DeleteMapping("/batch")
    public Result<String> batchDeleteFood(@RequestBody List<Long> ids) {
        try {
            if (ids == null || ids.isEmpty()) {
                return Result.fail("请选择要删除的食物");
            }
            
            boolean success = foodLibraryService.removeByIds(ids);
            if (success) {
                log.info("批量删除食物成功: {}", ids);
                return Result.success("批量删除成功");
            } else {
                return Result.fail("批量删除食物失败");
            }
        } catch (Exception e) {
            log.error("批量删除食物异常: {}", e.getMessage());
            return Result.error("批量删除食物异常: " + e.getMessage());
        }
    }

    /**
     * 更新食物状态
     */
    @PutMapping("/{id}/status/{status}")
    public Result<String> updateFoodStatus(@PathVariable Long id, @PathVariable Integer status) {
        try {
            FoodLibrary foodLibrary = foodLibraryService.getById(id);
            if (foodLibrary == null) {
                return Result.fail("食物不存在");
            }
            
            foodLibrary.setStatus(status);
            foodLibrary.setUpdatedAt(new Date());
            boolean success = foodLibraryService.updateById(foodLibrary);
            if (success) {
                log.info("更新食物状态成功: {} -> {}", id, status);
                return Result.success("状态更新成功");
            } else {
                return Result.fail("状态更新失败");
            }
        } catch (Exception e) {
            log.error("更新食物状态异常: {}", e.getMessage());
            return Result.error("更新食物状态异常: " + e.getMessage());
        }
    }

    /**
     * 获取所有食物分类（管理端）
     */
    @GetMapping("/categories")
    public Result<List<String>> getAllCategories() {
        LambdaQueryWrapper<FoodLibrary> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(FoodLibrary::getCategory)
                .groupBy(FoodLibrary::getCategory)
                .orderByAsc(FoodLibrary::getCategory);

        List<FoodLibrary> foodList = foodLibraryService.list(queryWrapper);
        List<String> categories = foodList.stream()
                .map(FoodLibrary::getCategory)
                .collect(Collectors.toList());

        return Result.success(categories);
    }

    /**
     * 搜索食物（管理端）
     */
    @GetMapping("/search")
    public Result<IPage<FoodLibrary>> searchFood(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        Page<FoodLibrary> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<FoodLibrary> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.and(wrapper -> wrapper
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
     * 高级搜索（多条件筛选）
     */
    @GetMapping("/advanced-search")
    public Result<IPage<FoodLibrary>> advancedSearch(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer status,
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

        if (name != null && !name.trim().isEmpty()) {
            queryWrapper.like(FoodLibrary::getName, name);
        }
        if (category != null && !category.trim().isEmpty()) {
            queryWrapper.eq(FoodLibrary::getCategory, category);
        }
        if (status != null) {
            queryWrapper.eq(FoodLibrary::getStatus, status);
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