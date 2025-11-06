package com.xslx.diet_exercise.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Users;
import com.xslx.diet_exercise.service.UsersService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户管理控制器 - 修复版本
 */
@Slf4j
@RestController
@RequestMapping("/api/admin/users")
public class UseradminController {

    @Autowired
    private UsersService usersService;

    /**
     * 分页查询用户列表
     */
    @GetMapping("/list")
    public Result getUserList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status) {

        log.info("获取用户列表 - page: {}, size: {}, keyword: {}, status: {}", page, size, keyword, status);
        
        Page<Users> pageInfo = new Page<>(page, size);
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();

        // 搜索条件
        if (StringUtils.hasText(keyword)) {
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
        response.put("data", result.getRecords());
        response.put("total", result.getTotal());
        response.put("page", result.getCurrent());
        response.put("size", result.getSize());

        return Result.success(response);
    }

    /**
     * 获取用户详情
     */
    @GetMapping("/{id}")
    public Result getUserById(@PathVariable Long id) {
        log.info("获取用户详情: {}", id);
        Users user = usersService.getById(id);
        if (user != null) {
            return Result.success(user);
        } else {
            return Result.error("用户不存在");
        }
    }

    /**
     * 添加用户
     */
    @PostMapping
    public Result addUser(@RequestBody Users user) {
        log.info("添加用户: {}", user.getUsername());
        
        // 数据验证
        if (!StringUtils.hasText(user.getUsername())) {
            return Result.error("用户名不能为空");
        }
        if (!StringUtils.hasText(user.getPassword())) {
            return Result.error("密码不能为空");
        }
        
        // 检查用户名是否已存在
        if (usersService.checkUsernameExists(user.getUsername())) {
            return Result.error("用户名已存在");
        }
        
        // 检查手机号是否已存在
        if (StringUtils.hasText(user.getPhone()) && usersService.checkPhoneExists(user.getPhone())) {
            return Result.error("手机号已存在");
        }
        
        // 检查邮箱是否已存在
        if (StringUtils.hasText(user.getEmail()) && usersService.checkEmailExists(user.getEmail())) {
            return Result.error("邮箱已存在");
        }

        // 密码加密
        String encryptedPassword = DigestUtils.md5DigestAsHex(user.getPassword().getBytes());
        user.setPassword(encryptedPassword);
        
        // 设置默认值
        if (user.getStatus() == null) {
            user.setStatus(1);
        }
        if (user.getIsAdmin() == null) {
            user.setIsAdmin(0);
        }
        user.setCreatedAt(new Date());
        user.setUpdatedAt(new Date());

        boolean success = usersService.save(user);
        if (success) {
            log.info("用户添加成功: {}", user.getUsername());
            return Result.success("用户添加成功");
        } else {
            return Result.error("用户添加失败");
        }
    }

    /**
     * 更新用户信息
     */
    @PutMapping("/{id}")
    public Result updateUser(@PathVariable Long id, @RequestBody Users user) {
        log.info("更新用户信息: {}", id);
        
        Users existingUser = usersService.getById(id);
        if (existingUser == null) {
            return Result.error("用户不存在");
        }

        // 检查手机号是否被其他用户使用
        if (StringUtils.hasText(user.getPhone()) && 
            !user.getPhone().equals(existingUser.getPhone())) {
            if (usersService.checkPhoneExists(user.getPhone())) {
                return Result.error("手机号已被其他用户使用");
            }
        }

        // 检查邮箱是否被其他用户使用
        if (StringUtils.hasText(user.getEmail()) && 
            !user.getEmail().equals(existingUser.getEmail())) {
            if (usersService.checkEmailExists(user.getEmail())) {
                return Result.error("邮箱已被其他用户使用");
            }
        }

        user.setId(id);
        user.setUpdatedAt(new Date());
        
        // 如果密码不为空，则加密密码
        if (StringUtils.hasText(user.getPassword())) {
            String encryptedPassword = DigestUtils.md5DigestAsHex(user.getPassword().getBytes());
            user.setPassword(encryptedPassword);
        } else {
            // 保持原密码
            user.setPassword(existingUser.getPassword());
        }

        boolean success = usersService.updateById(user);
        if (success) {
            log.info("用户信息更新成功: {}", id);
            return Result.success("用户信息更新成功");
        } else {
            return Result.error("用户信息更新失败");
        }
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public Result deleteUser(@PathVariable Long id) {
        log.info("删除用户: {}", id);
        boolean success = usersService.removeById(id);
        if (success) {
            log.info("用户删除成功: {}", id);
            return Result.success("用户删除成功");
        } else {
            return Result.error("用户删除失败");
        }
    }

    /**
     * 批量删除用户
     */
    @DeleteMapping("/batch")
    public Result batchDelete(@RequestBody Map<String, Object> params) {
        @SuppressWarnings("unchecked")
        List<Long> ids = (List<Long>) params.get("ids");
        log.info("批量删除用户: {}", ids);
        
        if (ids == null || ids.isEmpty()) {
            return Result.error("请选择要删除的用户");
        }

        boolean success = usersService.removeByIds(ids);
        if (success) {
            log.info("批量删除成功，删除数量: {}", ids.size());
            return Result.success("批量删除成功");
        } else {
            return Result.error("批量删除失败");
        }
    }

    /**
     * 更新用户状态
     */
    @PutMapping("/{id}/status")
    public Result updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> params) {
        Integer status = params.get("status");
        log.info("更新用户状态: {}, status: {}", id, status);
        
        if (status == null || (status != 0 && status != 1)) {
            return Result.error("状态值无效");
        }

        Users user = usersService.getById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }

        Users updateUser = new Users();
        updateUser.setId(id);
        updateUser.setStatus(status);
        updateUser.setUpdatedAt(new Date());

        boolean success = usersService.updateById(updateUser);
        if (success) {
            String action = status == 1 ? "启用" : "禁用";
            log.info("用户状态更新成功: {}, 状态: {}", id, action);
            return Result.success("用户" + action + "成功");
        } else {
            return Result.error("状态更新失败");
        }
    }

    /**
     * 获取统计数据
     */
    @GetMapping("/statistics")
    public Result getStatistics() {
        log.info("获取用户统计数据");
        
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();

        // 总用户数
        long totalUsers = usersService.count();

        // 活跃用户数
        queryWrapper.eq("status", 1);
        long activeUsers = usersService.count(queryWrapper);

        // 今日新增
        queryWrapper = new QueryWrapper<>();
        queryWrapper.ge("created_at", new java.sql.Date(System.currentTimeMillis()));
        long todayNew = usersService.count(queryWrapper);

        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalUsers", totalUsers);
        statistics.put("activeUsers", activeUsers);
        statistics.put("todayNew", todayNew);
        statistics.put("activeRate", totalUsers > 0 ? String.format("%.2f%%", (activeUsers * 100.0 / totalUsers)) : "0%");

        log.info("用户统计数据: {}", statistics);
        return Result.success(statistics);
    }
}