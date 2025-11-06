package com.xslx.diet_exercise.controller;


import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.FoodLibrary;
import com.xslx.diet_exercise.service.FoodLibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/foods")
@CrossOrigin
public class FoodLibraryController {

    @Autowired
    private FoodLibraryService foodLibraryService;

    private final String uploadDir = "uploads/foods/";

    /** 获取所有食物 */
    @GetMapping("/list")
    public Result list() {
        List<FoodLibrary> list = foodLibraryService.lambdaQuery().eq(FoodLibrary::getStatus, 1).list();
        return Result.success(list);
    }

    /** 根据ID获取详情 */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        FoodLibrary food = foodLibraryService.getById(id);
        return food != null ? Result.success(food) : Result.error("未找到该食物");
    }

    /** 添加食物（管理端） */
    @PostMapping("/add")
    public Result add(@RequestBody FoodLibrary food) {
        foodLibraryService.save(food);
        return Result.success("添加成功");
    }

    /** 更新食物 */
    @PutMapping("/update")
    public Result update(@RequestBody FoodLibrary food) {
        foodLibraryService.updateById(food);
        return Result.success("修改成功");
    }

    /** 删除食物 */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        foodLibraryService.removeById(id);
        return Result.success("删除成功");
    }

    /** 上传食物图片 */
    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();
        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        File dest = new File(dir, filename);
        file.transferTo(dest);
        return Result.success("/uploads/foods/" + filename);
    }
}
