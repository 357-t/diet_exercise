package com.xslx.diet_exercise.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.UserGoals;
import com.xslx.diet_exercise.service.UserGoalsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user-goals")
public class UserGoalsController {

    @Autowired
    private UserGoalsService userGoalsService;

    // 获取用户的所有目标
    @GetMapping("/user/{userId}")
    public Result<List<UserGoals>> getByUserId(@PathVariable Long userId) {
        QueryWrapper<UserGoals> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId).orderByDesc("created_at");
        List<UserGoals> list = userGoalsService.list(wrapper);
        return Result.success(list);
    }

    // 根据ID获取目标
    @GetMapping("/{id}")
    public Result<UserGoals> getById(@PathVariable Long id) {
        UserGoals goal = userGoalsService.getById(id);
        return Result.success(goal);
    }

    // 添加目标
    @PostMapping
    public Result<String> add(@RequestBody UserGoals goal) {
        goal.setCreatedAt(new Date());
        goal.setUpdatedAt(new Date());
        calculateProgress(goal);

        boolean saved = userGoalsService.save(goal);
        return saved ? Result.success("添加成功") : Result.fail("添加失败");
    }

    // 修改目标
    @PutMapping
    public Result<String> update(@RequestBody UserGoals goal) {
        goal.setUpdatedAt(new Date());
        calculateProgress(goal);

        boolean updated = userGoalsService.updateById(goal);
        return updated ? Result.success("修改成功") : Result.fail("修改失败");
    }

    // 删除目标
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        boolean removed = userGoalsService.removeById(id);
        return removed ? Result.success("删除成功") : Result.fail("删除失败");
    }

    // 获取用户目标统计
    // 获取用户目标统计
    @GetMapping("/stats/{userId}")
    public Result<Map<String, Object>> getStats(@PathVariable Long userId) {
        Map<String, Object> stats = new HashMap<>();

        QueryWrapper<UserGoals> queryWrapper = new QueryWrapper<>();

        // 总目标数 - count()返回long类型
        queryWrapper.eq("user_id", userId);
        long total = userGoalsService.count(queryWrapper);

        // 活跃目标数
        queryWrapper.clear();
        queryWrapper.eq("user_id", userId).eq("status", "进行中");
        long active = userGoalsService.count(queryWrapper);

        // 已完成目标数
        queryWrapper.clear();
        queryWrapper.eq("user_id", userId).eq("status", "已完成");
        long completed = userGoalsService.count(queryWrapper);

        // 逾期目标数
        queryWrapper.clear();
        queryWrapper.eq("user_id", userId).eq("status", "已过期");
        long overdue = userGoalsService.count(queryWrapper);

        stats.put("total", total);
        stats.put("active", active);
        stats.put("completed", completed);
        stats.put("overdue", overdue);

        return Result.success(stats);
    }

    // 计算进度
    private void calculateProgress(UserGoals goal) {
        if (goal.getCurrentValue() != null &&
                goal.getTargetValue() != null &&
                goal.getTargetValue().compareTo(BigDecimal.ZERO) > 0) {

            try {
                BigDecimal progress = goal.getCurrentValue()
                        .divide(goal.getTargetValue(), 4, BigDecimal.ROUND_HALF_UP)
                        .multiply(new BigDecimal("100"))
                        .setScale(2, BigDecimal.ROUND_HALF_UP);

                goal.setProgress(progress);

                // 自动更新状态
                if (progress.compareTo(new BigDecimal("100")) >= 0) {
                    goal.setStatus("已完成");
                } else if (goal.getStatus() == null || "未开始".equals(goal.getStatus())) {
                    goal.setStatus("进行中");
                }
            } catch (Exception e) {
                goal.setProgress(BigDecimal.ZERO);
            }
        } else {
            goal.setProgress(BigDecimal.ZERO);
            if (goal.getStatus() == null) {
                goal.setStatus("进行中");
            }
        }
    }
}