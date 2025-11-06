//package com.xslx.diet_exercise.controller.admin;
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
//@RestController
//@RequestMapping("/api/admin/recipes")
//public class RecipesAdminController {
//
//    @Autowired
//    private RecipesService recipesService;
//
//    @GetMapping("/list")
//    public Result<List<Recipes>> list() {
//        return Result.success(recipesService.list());
//    }
//
//    @PostMapping("/create")
//    public Result<String> create(@RequestBody Recipes recipe) {
//        boolean ok = recipesService.save(recipe);
//        return ok ? Result.success("添加成功") : Result.fail("添加失败");
//    }
//
//    @PutMapping("/update")
//    public Result<String> update(@RequestBody Recipes recipe) {
//        boolean ok = recipesService.updateById(recipe);
//        return ok ? Result.success("更新成功") : Result.fail("更新失败");
//    }
//
//    @DeleteMapping("/delete/{id}")
//    public Result<String> delete(@PathVariable Long id) {
//        boolean ok = recipesService.removeById(id);
//        return ok ? Result.success("删除成功") : Result.fail("删除失败");
//    }
//}
package com.xslx.diet_exercise.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Recipes;
import com.xslx.diet_exercise.service.RecipesService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/admin/recipes")
@CrossOrigin
public class RecipesAdminController {

    @Autowired
    private RecipesService recipesService;

    // 获取全部食谱
    @GetMapping("/list")
    public Result<List<Recipes>> list() {
        try {
            List<Recipes> list = recipesService.list();
            log.info("获取食谱列表成功，数量: {}", list.size());
            return Result.success(list);
        } catch (Exception e) {
            log.error("获取食谱列表失败: {}", e.getMessage());
            return Result.error("获取食谱列表失败");
        }
    }

    // 新增食谱
    @PostMapping("/create")
    public Result<String> create(@RequestBody Recipes recipe) {
        try {
            recipe.setStatus(1);
            recipe.setCreatedAt(LocalDateTime.now());

            boolean ok = recipesService.save(recipe);
            if (ok) {
                log.info("添加食谱成功: {}", recipe.getName());
                return Result.success("添加成功");
            } else {
                return Result.fail("添加失败");
            }
        } catch (Exception e) {
            log.error("添加食谱失败: {}", e.getMessage());
            return Result.error("添加失败: " + e.getMessage());
        }
    }

    // 修改食谱
    @PutMapping("/update")
    public Result<String> update(@RequestBody Recipes recipe) {
        try {
            boolean ok = recipesService.updateById(recipe);
            if (ok) {
                log.info("更新食谱成功: {}", recipe.getName());
                return Result.success("更新成功");
            } else {
                return Result.fail("更新失败");
            }
        } catch (Exception e) {
            log.error("更新食谱失败: {}", e.getMessage());
            return Result.error("更新失败: " + e.getMessage());
        }
    }

    // 删除食谱
    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Long id) {
        try {
            boolean ok = recipesService.removeById(id);
            if (ok) {
                log.info("删除食谱成功，ID: {}", id);
                return Result.success("删除成功");
            } else {
                return Result.fail("删除失败");
            }
        } catch (Exception e) {
            log.error("删除食谱失败: {}", e.getMessage());
            return Result.error("删除失败: " + e.getMessage());
        }
    }

    // 根据ID获取食谱详情
    @GetMapping("/detail/{id}")
    public Result<Recipes> detail(@PathVariable Long id) {
        try {
            Recipes recipe = recipesService.getById(id);
            if (recipe == null) {
                return Result.fail("未找到该食谱");
            }
            return Result.success(recipe);
        } catch (Exception e) {
            log.error("获取食谱详情失败: {}", e.getMessage());
            return Result.error("获取食谱详情失败");
        }
    }
}