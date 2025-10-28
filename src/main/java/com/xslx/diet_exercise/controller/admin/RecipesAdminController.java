//// RecipesAdminController.java
//package com.xslx.diet_exercise.controller.admin;
//
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.xslx.diet_exercise.common.Result;
//import com.xslx.diet_exercise.domain.Recipes;
//import com.xslx.diet_exercise.service.RecipesService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Arrays;
//import java.util.Date;
//import java.util.List;
//
//@Slf4j
//@RestController
//@RequestMapping("/admin/recipes")
//public class RecipesAdminController {
//
//    @Autowired
//    private RecipesService recipesService;
//
//    /**
//     * 添加食谱
//     */
//    @PostMapping
//    public Result<Recipes> addRecipes(@Validated @RequestBody Recipes recipes) {
//        recipes.setCreatedAt(new Date());
//        recipes.setStatus(1);
//        boolean success = recipesService.save(recipes);
//        return success ? Result.success(recipes) : Result.fail("添加失败");
//    }
//
//    /**
//     * 修改食谱
//     */
//    @PutMapping("/{id}")
//    public Result<Recipes> updateRecipes(@PathVariable Long id, @Validated @RequestBody Recipes recipes) {
//        recipes.setId(id);
//        boolean success = recipesService.updateById(recipes);
//        return success ? Result.success(recipes) : Result.fail("修改失败");
//    }
//
//    /**
//     * 删除食谱
//     */
//    @DeleteMapping("/{id}")
//    public Result<String> deleteRecipes(@PathVariable Long id) {
//        boolean success = recipesService.removeById(id);
//        return success ? Result.success("删除成功") : Result.fail("删除失败");
//    }
//
//    /**
//     * 批量删除食谱
//     */
//    @DeleteMapping("/batch")
//    public Result<String> batchDeleteRecipes(@RequestBody List<Long> ids) {
//        boolean success = recipesService.removeByIds(ids);
//        return success ? Result.success("批量删除成功") : Result.fail("批量删除失败");
//    }
//
//    /**
//     * 食谱详情
//     */
//    @GetMapping("/{id}")
//    public Result<Recipes> getRecipesDetail(@PathVariable Long id) {
//        Recipes recipes = recipesService.getById(id);
//        return recipes != null ? Result.success(recipes) : Result.fail("食谱不存在");
//    }
//
//    /**
//     * 食谱分页列表
//     */
//    @GetMapping("/page")
//    public Result<IPage<Recipes>> getRecipesPage(
//            @RequestParam(defaultValue = "1") Integer pageNum,
//            @RequestParam(defaultValue = "10") Integer pageSize,
//            @RequestParam(required = false) String name,
//            @RequestParam(required = false) String category,
//            @RequestParam(required = false) Integer status) {
//
//        Page<Recipes> page = new Page<>(pageNum, pageSize);
//        LambdaQueryWrapper<Recipes> queryWrapper = new LambdaQueryWrapper<>();
//
//        if (name != null && !name.trim().isEmpty()) {
//            queryWrapper.like(Recipes::getName, name);
//        }
//        if (category != null && !category.trim().isEmpty()) {
//            queryWrapper.eq(Recipes::getCategory, category);
//        }
//        if (status != null) {
//            queryWrapper.eq(Recipes::getStatus, status);
//        }
//
//        queryWrapper.orderByDesc(Recipes::getCreatedAt);
//        IPage<Recipes> result = recipesService.page(page, queryWrapper);
//        return Result.success(result);
//    }
//
//    /**
//     * 更新食谱状态
//     */
//    @PutMapping("/{id}/status")
//    public Result<String> updateRecipesStatus(@PathVariable Long id, @RequestParam Integer status) {
//        Recipes recipes = new Recipes();
//        recipes.setId(id);
//        recipes.setStatus(status);
//        boolean success = recipesService.updateById(recipes);
//        return success ? Result.success("状态更新成功") : Result.fail("状态更新失败");
//    }
//
//    /**
//     * 食谱营养分析统计
//     */
//    @GetMapping("/nutrition/analysis")
//    public Result<Object> getNutritionAnalysis() {
//        // 这里可以实现营养分析逻辑，比如：
//        // - 各分类食谱的平均热量
//        // - 高蛋白食谱统计
//        // - 低卡食谱统计等
//        // 由于需要复杂查询，建议在Service层实现
//
//        return Result.success("营养分析数据");
//    }
//}