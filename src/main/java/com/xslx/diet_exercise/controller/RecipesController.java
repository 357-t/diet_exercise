package com.xslx.diet_exercise.controller;

import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Recipes;
import com.xslx.diet_exercise.service.RecipesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/recipes")
@CrossOrigin
public class RecipesController {

    @Autowired
    private RecipesService recipesService;

    private final String uploadDir = "uploads/recipes/";

    /** 查询所有食谱 */
    @GetMapping("/list")
    public Result list() {
        List<Recipes> list = recipesService.lambdaQuery().eq(Recipes::getStatus, 1).list();
        return Result.success(list);
    }

    /** 根据ID获取详情 */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        Recipes r = recipesService.getById(id);
        return r != null ? Result.success(r) : Result.error("未找到该食谱");
    }

    /** 新增食谱（管理端） */
    @PostMapping("/add")
    public Result add(@RequestBody Recipes recipes) {
        recipesService.save(recipes);
        return Result.success("新增成功");
    }

    /** 修改食谱 */
    @PutMapping("/update")
    public Result update(@RequestBody Recipes recipes) {
        recipesService.updateById(recipes);
        return Result.success("修改成功");
    }

    /** 删除食谱 */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        recipesService.removeById(id);
        return Result.success("删除成功");
    }

    /** 上传图片 */
    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();
        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        File dest = new File(dir, filename);
        file.transferTo(dest);
        return Result.success("/uploads/recipes/" + filename);
    }
}
