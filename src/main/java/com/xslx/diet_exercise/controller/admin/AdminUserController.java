//package com.xslx.diet_exercise.controller.admin;
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.xslx.diet_exercise.common.Result;
//import com.xslx.diet_exercise.domain.Users;
//import com.xslx.diet_exercise.service.UsersService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Date;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
///**
// * 管理端用户管理接口
// */
//@RestController
//@RequestMapping("/admin/users")
//@CrossOrigin
//public class AdminUserController {
//
//    @Autowired
//    private UsersService usersService;
//
//    /**
//     * 分页查询用户列表
//     * @param page 当前页码
//     * @param size 每页数量
//     * @param status 用户状态 (null=全部, 1=活跃, 0=未激活)
//     * @param keyword 搜索关键词
//     */
//    @GetMapping("/list")
//    public Result<Page<Users>> getUserList(
//            @RequestParam(defaultValue = "1") Integer page,
//            @RequestParam(defaultValue = "10") Integer size,
//            @RequestParam(required = false) Integer status,
//            @RequestParam(required = false) String keyword) {
//
//        Page<Users> userPage = new Page<>(page, size);
//        QueryWrapper<Users> wrapper = new QueryWrapper<>();
//
//        // 状态筛选
//        if (status != null) {
//            wrapper.eq("status", status);
//        }
//
//        // 关键词搜索(用户名、手机、邮箱)
//        if (keyword != null && !keyword.trim().isEmpty()) {
//            wrapper.and(w -> w.like("username", keyword)
//                    .or().like("phone", keyword)
//                    .or().like("email", keyword));
//        }
//
//        // 排序
//        wrapper.orderByDesc("created_at");
//
//        Page<Users> result = usersService.page(userPage, wrapper);
//
//        // 隐藏密码
//        result.getRecords().forEach(user -> user.setPassword(null));
//
//        return Result.success(result);
//    }
//
//    /**
//     * 获取用户详情
//     */
//    @GetMapping("/{id}")
//    public Result<Users> getUserDetail(@PathVariable Long id) {
//        Users user = usersService.getById(id);
//        if (user == null) {
//            return Result.fail("用户不存在");
//        }
//
//        // 隐藏密码
//        user.setPassword(null);
//
//        return Result.success(user);
//    }
//
//    /**
//     * 添加用户
//     */
//    @PostMapping("/add")
//    public Result<String> addUser(@RequestBody Users user) {
//        // 检查用户名是否存在
//        QueryWrapper<Users> wrapper = new QueryWrapper<>();
//        wrapper.eq("username", user.getUsername());
//        if (usersService.count(wrapper) > 0) {
//            return Result.fail("用户名已存在");
//        }
//
//        // 检查手机号是否存在
//        if (user.getPhone() != null && !user.getPhone().isEmpty()) {
//            wrapper = new QueryWrapper<>();
//            wrapper.eq("phone", user.getPhone());
//            if (usersService.count(wrapper) > 0) {
//                return Result.fail("手机号已被使用");
//            }
//        }
//
//        // 检查邮箱是否存在
//        if (user.getEmail() != null && !user.getEmail().isEmpty()) {
//            wrapper = new QueryWrapper<>();
//            wrapper.eq("email", user.getEmail());
//            if (usersService.count(wrapper) > 0) {
//                return Result.fail("邮箱已被使用");
//            }
//        }
//
//        // 设置默认值
//        user.setCreatedAt(new Date());
//        user.setUpdatedAt(new Date());
//        if (user.getStatus() == null) {
//            user.setStatus(1); // 默认活跃
//        }
//        if (user.getIsAdmin() == null) {
//            user.setIsAdmin(0); // 默认非管理员
//        }
//
//        boolean success = usersService.save(user);
//        return success ? Result.success("用户添加成功") : Result.fail("用户添加失败");
//    }
//
//    /**
//     * 更新用户信息
//     */
//    @PutMapping("/update")
//    public Result<String> updateUser(@RequestBody Users user) {
//        if (user.getId() == null) {
//            return Result.fail("用户ID不能为空");
//        }
//
//        Users existUser = usersService.getById(user.getId());
//        if (existUser == null) {
//            return Result.fail("用户不存在");
//        }
//
//        // 检查用户名是否重复
//        if (user.getUsername() != null && !user.getUsername().equals(existUser.getUsername())) {
//            QueryWrapper<Users> wrapper = new QueryWrapper<>();
//            wrapper.eq("username", user.getUsername());
//            wrapper.ne("id", user.getId());
//            if (usersService.count(wrapper) > 0) {
//                return Result.fail("用户名已存在");
//            }
//        }
//
//        // 检查手机号是否重复
//        if (user.getPhone() != null && !user.getPhone().isEmpty() &&
//                !user.getPhone().equals(existUser.getPhone())) {
//            QueryWrapper<Users> wrapper = new QueryWrapper<>();
//            wrapper.eq("phone", user.getPhone());
//            wrapper.ne("id", user.getId());
//            if (usersService.count(wrapper) > 0) {
//                return Result.fail("手机号已被使用");
//            }
//        }
//
//        // 检查邮箱是否重复
//        if (user.getEmail() != null && !user.getEmail().isEmpty() &&
//                !user.getEmail().equals(existUser.getEmail())) {
//            QueryWrapper<Users> wrapper = new QueryWrapper<>();
//            wrapper.eq("email", user.getEmail());
//            wrapper.ne("id", user.getId());
//            if (usersService.count(wrapper) > 0) {
//                return Result.fail("邮箱已被使用");
//            }
//        }
//
//        // 如果密码为空，则不更新密码
//        if (user.getPassword() == null || user.getPassword().isEmpty()) {
//            user.setPassword(null);
//        }
//
//        user.setUpdatedAt(new Date());
//        boolean success = usersService.updateById(user);
//        return success ? Result.success("用户更新成功") : Result.fail("用户更新失败");
//    }
//
//    /**
//     * 删除用户
//     */
//    @DeleteMapping("/{id}")
//    public Result<String> deleteUser(@PathVariable Long id) {
//        Users user = usersService.getById(id);
//        if (user == null) {
//            return Result.fail("用户不存在");
//        }
//
//        // 不允许删除管理员
//        if (user.getIsAdmin() != null && user.getIsAdmin() == 1) {
//            return Result.fail("不允许删除管理员账户");
//        }
//
//        boolean success = usersService.removeById(id);
//        return success ? Result.success("用户删除成功") : Result.fail("用户删除失败");
//    }
//
//    /**
//     * 批量删除用户
//     */
//    @DeleteMapping("/batch")
//    public Result<String> batchDeleteUsers(@RequestBody List<Long> ids) {
//        if (ids == null || ids.isEmpty()) {
//            return Result.fail("请选择要删除的用户");
//        }
//
//        // 检查是否包含管理员
//        QueryWrapper<Users> wrapper = new QueryWrapper<>();
//        wrapper.in("id", ids);
//        wrapper.eq("is_admin", 1);
//        if (usersService.count(wrapper) > 0) {
//            return Result.fail("选中的用户中包含管理员,无法删除");
//        }
//
//        boolean success = usersService.removeByIds(ids);
//        return success ? Result.success("批量删除成功") : Result.fail("批量删除失败");
//    }
//
//    /**
//     * 修改用户状态
//     */
//    @PutMapping("/{id}/status")
//    public Result<String> updateUserStatus(@PathVariable Long id, @RequestParam Integer status) {
//        Users user = usersService.getById(id);
//        if (user == null) {
//            return Result.fail("用户不存在");
//        }
//
//        user.setStatus(status);
//        user.setUpdatedAt(new Date());
//        boolean success = usersService.updateById(user);
//        return success ? Result.success("状态更新成功") : Result.fail("状态更新失败");
//    }
//
//    /**
//     * 设置管理员权限
//     */
//    @PutMapping("/{id}/admin")
//    public Result<String> setAdminRole(@PathVariable Long id, @RequestParam Integer isAdmin) {
//        Users user = usersService.getById(id);
//        if (user == null) {
//            return Result.fail("用户不存在");
//        }
//
//        user.setIsAdmin(isAdmin);
//        user.setUpdatedAt(new Date());
//        boolean success = usersService.updateById(user);
//        return success ? Result.success("权限设置成功") : Result.fail("权限设置失败");
//    }
//
//    /**
//     * 重置用户密码
//     */
//    @PutMapping("/{id}/resetPassword")
//    public Result<String> resetPassword(@PathVariable Long id, @RequestParam String newPassword) {
//        Users user = usersService.getById(id);
//        if (user == null) {
//            return Result.fail("用户不存在");
//        }
//
//        // 这里应该对密码进行加密处理
//        // 示例：user.setPassword(passwordEncoder.encode(newPassword));
//        user.setPassword(newPassword);
//        user.setUpdatedAt(new Date());
//        boolean success = usersService.updateById(user);
//        return success ? Result.success("密码重置成功") : Result.fail("密码重置失败");
//    }
//
//    /**
//     * 获取用户统计数据
//     */
//    @GetMapping("/statistics")
//    public Result<Map<String, Object>> getUserStatistics() {
//        Map<String, Object> stats = new HashMap<>();
//
//        // 总用户数
//        long totalUsers = usersService.count();
//        stats.put("totalUsers", totalUsers);
//
//        // 活跃用户数
//        QueryWrapper<Users> activeWrapper = new QueryWrapper<>();
//        activeWrapper.eq("status", 1);
//        long activeUsers = usersService.count(activeWrapper);
//        stats.put("activeUsers", activeUsers);
//
//        // 未激活用户数
//        QueryWrapper<Users> inactiveWrapper = new QueryWrapper<>();
//        inactiveWrapper.eq("status", 0);
//        long inactiveUsers = usersService.count(inactiveWrapper);
//        stats.put("inactiveUsers", inactiveUsers);
//
//        // 管理员数量
//        QueryWrapper<Users> adminWrapper = new QueryWrapper<>();
//        adminWrapper.eq("is_admin", 1);
//        long adminUsers = usersService.count(adminWrapper);
//        stats.put("adminUsers", adminUsers);
//
//        // 计算活跃度百分比
//        if (totalUsers > 0) {
//            double activeRate = (double) activeUsers / totalUsers * 100;
//            stats.put("activeRate", String.format("%.1f%%", activeRate));
//        } else {
//            stats.put("activeRate", "0%");
//        }
//
//        // 最近7天新增用户
//        Date sevenDaysAgo = new Date(System.currentTimeMillis() - 7 * 24 * 60 * 60 * 1000);
//        QueryWrapper<Users> recentWrapper = new QueryWrapper<>();
//        recentWrapper.ge("created_at", sevenDaysAgo);
//        long recentUsers = usersService.count(recentWrapper);
//        stats.put("recentUsers", recentUsers);
//
//        return Result.success(stats);
//    }
//
//    /**
//     * 获取用户增长趋势(最近7天)
//     */
//    @GetMapping("/growth")
//    public Result<Map<String, Object>> getUserGrowth() {
//        Map<String, Object> growth = new HashMap<>();
//
//        // 这里简化处理，实际项目中应该按日期分组统计
//        // 可以使用 SQL 的 DATE_FORMAT 或 MyBatis-Plus 的自定义 SQL
//        String[] dates = {"10-19", "10-20", "10-21", "10-22", "10-23", "10-24", "10-25"};
//        Integer[] counts = {1050, 1080, 1120, 1160, 1190, 1220, 1248};
//
//        growth.put("dates", dates);
//        growth.put("counts", counts);
//
//        return Result.success(growth);
//    }
//
//    /**
//     * 获取性别分布统计
//     */
//    @GetMapping("/gender-stats")
//    public Result<Map<String, Object>> getGenderStats() {
//        Map<String, Object> stats = new HashMap<>();
//
//        // 男性用户数
//        QueryWrapper<Users> maleWrapper = new QueryWrapper<>();
//        maleWrapper.eq("gender", 1);
//        long maleCount = usersService.count(maleWrapper);
//        stats.put("male", maleCount);
//
//        // 女性用户数
//        QueryWrapper<Users> femaleWrapper = new QueryWrapper<>();
//        femaleWrapper.eq("gender", 2);
//        long femaleCount = usersService.count(femaleWrapper);
//        stats.put("female", femaleCount);
//
//        // 未知性别用户数
//        QueryWrapper<Users> unknownWrapper = new QueryWrapper<>();
//        unknownWrapper.isNull("gender").or().eq("gender", 0);
//        long unknownCount = usersService.count(unknownWrapper);
//        stats.put("unknown", unknownCount);
//
//        return Result.success(stats);
//    }
//}