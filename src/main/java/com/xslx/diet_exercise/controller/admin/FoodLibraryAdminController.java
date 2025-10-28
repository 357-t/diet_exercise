//// FoodLibraryAdminController.java
//package com.xslx.diet_exercise.controller.admin;
//
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.xslx.diet_exercise.common.Result;
//import com.xslx.diet_exercise.domain.FoodLibrary;
//import com.xslx.diet_exercise.service.FoodLibraryService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Date;
//import java.util.List;
//
//@Slf4j
//@RestController
//@RequestMapping("/admin/food-library")
//public class FoodLibraryAdminController {
//
//    @Autowired
//    private FoodLibraryService foodLibraryService;
//
//    /**
//     * 添加食物
//     */
//    @PostMapping
//    public Result<FoodLibrary> addFood(@Validated @RequestBody FoodLibrary foodLibrary) {
//        foodLibrary.setCreatedAt(new Date());
//        foodLibrary.setUpdatedAt(new Date());
//        foodLibrary.setStatus(1);
//        boolean success = foodLibraryService.save(foodLibrary);
//        return success ? Result.success(foodLibrary) : Result.fail("添加失败");
//    }
//
//    /**
//     * 修改食物
//     */
//    @PutMapping("/{id}")
//    public Result<FoodLibrary> updateFood(@PathVariable Long id, @Validated @RequestBody FoodLibrary foodLibrary) {
//        foodLibrary.setId(id);
//        foodLibrary.setUpdatedAt(new Date());
//        boolean success = foodLibraryService.updateById(foodLibrary);
//        return success ? Result.success(foodLibrary) : Result.fail("修改失败");
//    }
//
//    /**
//     * 删除食物
//     */
//    @DeleteMapping("/{id}")
//    public Result<String> deleteFood(@PathVariable Long id) {
//        boolean success = foodLibraryService.removeById(id);
//        return success ? Result.success("删除成功") : Result.fail("删除失败");
//    }
//
//    /**
//     * 批量删除食物
//     */
//    @DeleteMapping("/batch")
//    public Result<String> batchDeleteFood(@RequestBody List<Long> ids) {
//        boolean success = foodLibraryService.removeByIds(ids);
//        return success ? Result.success("批量删除成功") : Result.fail("批量删除失败");
//    }
//
//    /**
//     * 食物详情
//     */
//    @GetMapping("/{id}")
//    public Result<FoodLibrary> getFoodDetail(@PathVariable Long id) {
//        FoodLibrary foodLibrary = foodLibraryService.getById(id);
//        return foodLibrary != null ? Result.success(foodLibrary) : Result.fail("食物不存在");
//    }
//
//    /**
//     * 食物分页列表
//     */
//    @GetMapping("/page")
//    public Result<IPage<FoodLibrary>> getFoodPage(
//            @RequestParam(defaultValue = "1") Integer pageNum,
//            @RequestParam(defaultValue = "10") Integer pageSize,
//            @RequestParam(required = false) String name,
//            @RequestParam(required = false) String category,
//            @RequestParam(required = false) Integer status) {
//
//        Page<FoodLibrary> page = new Page<>(pageNum, pageSize);
//        LambdaQueryWrapper<FoodLibrary> queryWrapper = new LambdaQueryWrapper<>();
//
//        if (name != null && !name.trim().isEmpty()) {
//            queryWrapper.like(FoodLibrary::getName, name);
//        }
//        if (category != null && !category.trim().isEmpty()) {
//            queryWrapper.eq(FoodLibrary::getCategory, category);
//        }
//        if (status != null) {
//            queryWrapper.eq(FoodLibrary::getStatus, status);
//        }
//
//        queryWrapper.orderByDesc(FoodLibrary::getUpdatedAt);
//        IPage<FoodLibrary> result = foodLibraryService.page(page, queryWrapper);
//        return Result.success(result);
//    }
//
//    /**
//     * 更新食物状态
//     */
//    @PutMapping("/{id}/status")
//    public Result<String> updateFoodStatus(@PathVariable Long id, @RequestParam Integer status) {
//        FoodLibrary foodLibrary = new FoodLibrary();
//        foodLibrary.setId(id);
//        foodLibrary.setStatus(status);
//        foodLibrary.setUpdatedAt(new Date());
//        boolean success = foodLibraryService.updateById(foodLibrary);
//        return success ? Result.success("状态更新成功") : Result.fail("状态更新失败");
//    }
//}