//package com.xslx.diet_exercise.controller.user;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//
//import com.xslx.diet_exercise.common.Result;
//import com.xslx.diet_exercise.domain.Recipes;
//import com.xslx.diet_exercise.service.RecipesService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//
//@RestController
//@RequestMapping("/api/user/recipes")
//public class RecipesUserController {
//
//    @Autowired
//    private RecipesService recipesService;
//
//    @GetMapping("/list")
//    public Result<List<Recipes>> list() {
//        List<Recipes> list = recipesService.list(new QueryWrapper<Recipes>().eq("status", 1));
//        return Result.success(list);
//    }
//
//    @GetMapping("/detail/{id}")
//    public Result<Recipes> detail(@PathVariable Long id) {
//        Recipes recipe = recipesService.getById(id);
//        if (recipe == null) {
//            return Result.fail("未找到该食谱");
//        }
//        return Result.success(recipe);
//    }
//}
////这样所有的返回值就会自动使用：
////
////Result.success() / Result.fail() / Result.error()
////
////
////而且前端 Axios 调用 res.data.data 的结构仍然兼容。
package com.xslx.diet_exercise.controller.user;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Recipes;
import com.xslx.diet_exercise.service.RecipesService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/user/recipes")
@CrossOrigin
public class RecipesUserController {

    @Autowired
    private RecipesService recipesService;

    @GetMapping("/list")
    public Result<List<Recipes>> list() {
        try {
            List<Recipes> list = recipesService.list(new QueryWrapper<Recipes>().eq("status", 1));
            log.info("用户获取启用食谱列表成功，数量: {}", list.size());
            return Result.success(list);
        } catch (Exception e) {
            log.error("用户获取食谱列表失败: {}", e.getMessage());
            return Result.error("获取食谱列表失败");
        }
    }

    @GetMapping("/detail/{id}")
    public Result<Recipes> detail(@PathVariable Long id) {
        try {
            Recipes recipe = recipesService.getById(id);
            if (recipe == null) {
                return Result.fail("未找到该食谱");
            }
            return Result.success(recipe);
        } catch (Exception e) {
            log.error("用户获取食谱详情失败: {}", e.getMessage());
            return Result.error("获取食谱详情失败");
        }
    }
}