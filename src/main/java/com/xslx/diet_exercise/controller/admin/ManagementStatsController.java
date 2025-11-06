package com.xslx.diet_exercise.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.FoodLibrary;
import com.xslx.diet_exercise.domain.Recipes;
import com.xslx.diet_exercise.domain.Users;
import com.xslx.diet_exercise.service.FoodLibraryService;
import com.xslx.diet_exercise.service.RecipesService;
import com.xslx.diet_exercise.service.UsersService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/management/stats")
public class ManagementStatsController {

    @Autowired
    private UsersService usersService;

    @Autowired
    private FoodLibraryService foodLibraryService;

    @Autowired
    private RecipesService recipesService;

    /**
     * 获取系统概览统计
     */
    @GetMapping("/overview")
    public Result<Map<String, Object>> getOverviewStats() {
        try {
            Map<String, Object> stats = new HashMap<>();

            // 用户统计
            QueryWrapper<Users> userWrapper = new QueryWrapper<>();
            long totalUsers = usersService.count(userWrapper);
            stats.put("totalUsers", totalUsers);

            QueryWrapper<Users> activeUserWrapper = new QueryWrapper<>();
            activeUserWrapper.eq("status", 1);
            long activeUsers = usersService.count(activeUserWrapper);
            stats.put("activeUsers", activeUsers);

            // 食物库统计
            QueryWrapper<FoodLibrary> foodWrapper = new QueryWrapper<>();
            long totalFoods = foodLibraryService.count(foodWrapper);
            stats.put("totalFoods", totalFoods);

            QueryWrapper<FoodLibrary> activeFoodWrapper = new QueryWrapper<>();
            activeFoodWrapper.eq("status", 1);
            long activeFoods = foodLibraryService.count(activeFoodWrapper);
            stats.put("activeFoods", activeFoods);

            // 食谱统计
            QueryWrapper<Recipes> recipeWrapper = new QueryWrapper<>();
            long totalRecipes = recipesService.count(recipeWrapper);
            stats.put("totalRecipes", totalRecipes);

            QueryWrapper<Recipes> activeRecipeWrapper = new QueryWrapper<>();
            activeRecipeWrapper.eq("status", 1);
            long activeRecipes = recipesService.count(activeRecipeWrapper);
            stats.put("activeRecipes", activeRecipes);

            log.info("获取系统概览统计成功: {}", stats);
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取系统概览统计异常", e);
            return Result.error("获取统计失败");
        }
    }
}