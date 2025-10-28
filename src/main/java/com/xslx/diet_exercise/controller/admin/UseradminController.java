package com.xslx.diet_exercise.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xslx.diet_exercise.domain.Users;
import com.xslx.diet_exercise.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户管理控制器
 */
@RestController
@RequestMapping("/api/admin/users")
@CrossOrigin(origins = "*")
public class UseradminController {

    @Autowired
    private UsersService usersService;

    /**
     * 分页查询用户列表
     */
    @GetMapping("/list")
    public Map<String, Object> getUserList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status) {

        Page<Users> pageInfo = new Page<>(page, size);
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();

        // 搜索条件
        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like("username", keyword)
                       .or()
                       .like("phone", keyword)
                       .or()
                       .like("email", keyword);
        }

        // 状态筛选
        if (status != null) {
            queryWrapper.eq("status", status);
        }

        // 按创建时间倒序
        queryWrapper.orderByDesc("created_at");

        Page<Users> result = usersService.page(pageInfo, queryWrapper);

        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "查询成功");
        response.put("data", result.getRecords());
        response.put("total", result.getTotal());
        response.put("page", result.getCurrent());
        response.put("size", result.getSize());

        return response;
    }

    /**
     * 获取用户详情
     */
    @GetMapping("/{id}")
    public Map<String, Object> getUserById(@PathVariable Long id) {
        Users user = usersService.getById(id);

        Map<String, Object> response = new HashMap<>();
        if (user != null) {
            response.put("code", 200);
            response.put("message", "查询成功");
            response.put("data", user);
        } else {
            response.put("code", 404);
            response.put("message", "用户不存在");
        }

        return response;
    }

    /**
     * 添加用户
     */
    @PostMapping
    public Map<String, Object> addUser(@RequestBody Users user) {
        boolean success = usersService.save(user);

        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 200 : 500);
        response.put("message", success ? "添加成功" : "添加失败");

        return response;
    }

    /**
     * 更新用户信息
     */
    @PutMapping("/{id}")
    public Map<String, Object> updateUser(@PathVariable Long id, @RequestBody Users user) {
        user.setId(id);
        boolean success = usersService.updateById(user);

        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 200 : 500);
        response.put("message", success ? "更新成功" : "更新失败");

        return response;
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public Map<String, Object> deleteUser(@PathVariable Long id) {
        boolean success = usersService.removeById(id);

        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 200 : 500);
        response.put("message", success ? "删除成功" : "删除失败");

        return response;
    }

    /**
     * 批量删除用户
     */
    @DeleteMapping("/batch")
    public Map<String, Object> batchDelete(@RequestBody Map<String, Object> params) {
        @SuppressWarnings("unchecked")
        java.util.List<Long> ids = (java.util.List<Long>) params.get("ids");
        boolean success = usersService.removeByIds(ids);

        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 200 : 500);
        response.put("message", success ? "批量删除成功" : "批量删除失败");

        return response;
    }

    /**
     * 更新用户状态
     */
    @PutMapping("/{id}/status")
    public Map<String, Object> updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> params) {
        Users user = new Users();
        user.setId(id);
        user.setStatus(params.get("status"));
        boolean success = usersService.updateById(user);

        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 200 : 500);
        response.put("message", success ? "状态更新成功" : "状态更新失败");

        return response;
    }

    /**
     * 获取统计数据
     */
    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();

        // 总用户数
        long totalUsers = usersService.count();

        // 活跃用户数
        queryWrapper.eq("status", 1);
        long activeUsers = usersService.count(queryWrapper);

        // 今日新增
        queryWrapper = new QueryWrapper<>();
        queryWrapper.ge("created_at", new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()));
        long todayNew = usersService.count(queryWrapper);

        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalUsers", totalUsers);
        statistics.put("activeUsers", activeUsers);
        statistics.put("todayNew", todayNew);
        statistics.put("activeRate", totalUsers > 0 ? (activeUsers * 100 / totalUsers) + "%" : "0%");

        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "查询成功");
        response.put("data", statistics);

        return response;
    }
}