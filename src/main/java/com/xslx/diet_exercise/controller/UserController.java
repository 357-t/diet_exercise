package com.xslx.diet_exercise.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Users;
import com.xslx.diet_exercise.dto.LoginDTO;
import com.xslx.diet_exercise.dto.RegisterDTO;
import com.xslx.diet_exercise.dto.UpdateProfileDTO;
import com.xslx.diet_exercise.service.UsersService;
import com.xslx.diet_exercise.vo.UserVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@Validated
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UsersService usersService;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result login(@RequestBody Users users) {
        Users loginUser = usersService.getOne(
                new QueryWrapper<Users>()
                        .eq("username", users.getUsername())
                        .eq("password", users.getPassword())
        );
        return loginUser != null ? Result.success(loginUser) : Result.error("用户名或密码错误");
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result register(@Valid @RequestBody RegisterDTO registerDTO) {
        try {
            UserVO userVO = usersService.register(registerDTO);
            log.info("用户注册成功: {}", registerDTO.getUsername());
            return Result.success(userVO);
        } catch (Exception e) {
            log.error("用户注册失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取用户资料 - 修复这个接口
     * GET /api/v1/users/profile/{id}
     */
    @GetMapping("/profile/{id}")
    public Result<UserVO> getProfile(@PathVariable Long id) {
        try {
            UserVO userVO = usersService.getProfileById(id);
            return Result.success(userVO);
        } catch (Exception e) {
            log.error("获取用户资料失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }

    /**
     * 更新用户资料
     * PUT /api/v1/users/profile
     */
    @PutMapping("/profile")
    public Result<UserVO> updateProfile(@Valid @RequestBody UpdateProfileDTO updateProfileDTO) {
        try {
            UserVO userVO = usersService.updateProfile(updateProfileDTO);
            log.info("用户资料更新成功: {}", updateProfileDTO.getId());
            return Result.success(userVO);
        } catch (Exception e) {
            log.error("用户资料更新失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }

    /**
     * 检查用户名是否存在
     */
    @GetMapping("/check-username")
    public Result<Boolean> checkUsername(@RequestParam String username) {
        boolean exists = usersService.checkUsernameExists(username);
        String message = exists ? "用户名已存在" : "用户名可用";
        return Result.success(exists).add("message", message);
    }

    /**
     * 检查手机号是否存在
     */
    @GetMapping("/check-phone")
    public Result<Boolean> checkPhone(@RequestParam String phone) {
        boolean exists = usersService.checkPhoneExists(phone);
        String message = exists ? "手机号已存在" : "手机号可用";
        return Result.success(exists).add("message", message);
    }

    /**
     * 检查邮箱是否存在
     */
    @GetMapping("/check-email")
    public Result<Boolean> checkEmail(@RequestParam String email) {
        boolean exists = usersService.checkEmailExists(email);
        String message = exists ? "邮箱已存在" : "邮箱可用";
        return Result.success(exists).add("message", message);
    }
}