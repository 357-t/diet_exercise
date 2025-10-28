package com.xslx.diet_exercise.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.FoodLibrary;
import com.xslx.diet_exercise.domain.Recipes;
import com.xslx.diet_exercise.service.FoodLibraryService;
import com.xslx.diet_exercise.service.RecipesService;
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
    private RecipesService recipesService;

    @Autowired
    private FoodLibraryService foodLibraryService;

    /**
     * 获取系统统计信息
     */
    @GetMapping("/overview")
    public Result<Map<String, Object>> getSystemOverview() {
        Map<String, Object> stats = new HashMap<>();

        // 食谱统计
        long totalRecipes = recipesService.count();
        long activeRecipes = recipesService.count(new LambdaQueryWrapper<Recipes>().eq(Recipes::getStatus, 1));
        long inactiveRecipes = recipesService.count(new LambdaQueryWrapper<Recipes>().eq(Recipes::getStatus, 0));

        // 食物库统计
        long totalFoods = foodLibraryService.count();
        long activeFoods = foodLibraryService.count(new LambdaQueryWrapper<FoodLibrary>().eq(FoodLibrary::getStatus, 1));
        long inactiveFoods = foodLibraryService.count(new LambdaQueryWrapper<FoodLibrary>().eq(FoodLibrary::getStatus, 0));

        stats.put("totalRecipes", totalRecipes);
        stats.put("activeRecipes", activeRecipes);
        stats.put("inactiveRecipes", inactiveRecipes);
        stats.put("totalFoods", totalFoods);
        stats.put("activeFoods", activeFoods);
        stats.put("inactiveFoods", inactiveFoods);

        return Result.success(stats);
    }
}