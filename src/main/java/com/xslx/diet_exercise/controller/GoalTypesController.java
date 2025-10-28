package com.xslx.diet_exercise.controller;

import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.GoalTypes;
import com.xslx.diet_exercise.service.GoalTypesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/goal-types")
public class GoalTypesController {

    @Autowired
    private GoalTypesService goalTypesService;

    // 获取所有目标类型
    @GetMapping
    public Result<List<GoalTypes>> getAll() {
        List<GoalTypes> list = goalTypesService.list();
        return Result.success(list);
    }

    // 根据ID获取
    @GetMapping("/{id}")
    public Result<GoalTypes> getById(@PathVariable Long id) {
        GoalTypes goalType = goalTypesService.getById(id);
        return Result.success(goalType);
    }

    // 添加目标类型
    @PostMapping
    public Result<String> add(@RequestBody GoalTypes goalType) {
        goalType.setCreatedAt(new Date());
        boolean saved = goalTypesService.save(goalType);
        return saved ? Result.success("添加成功") : Result.fail("添加失败");
    }

    // 修改目标类型
    @PutMapping
    public Result<String> update(@RequestBody GoalTypes goalType) {
        boolean updated = goalTypesService.updateById(goalType);
        return updated ? Result.success("修改成功") : Result.fail("修改失败");
    }

    // 删除目标类型
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        boolean removed = goalTypesService.removeById(id);
        return removed ? Result.success("删除成功") : Result.fail("删除失败");
    }
}