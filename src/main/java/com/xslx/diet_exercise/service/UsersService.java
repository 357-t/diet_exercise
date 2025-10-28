package com.xslx.diet_exercise.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xslx.diet_exercise.domain.Users;
import com.xslx.diet_exercise.dto.LoginDTO;
import com.xslx.diet_exercise.dto.RegisterDTO;
import com.xslx.diet_exercise.dto.UpdateProfileDTO;
import com.xslx.diet_exercise.vo.UserVO;

/**
 * @author 27949
 * @description 针对表【users】的数据库操作Service
 * @createDate 2025-10-23 15:58:09
 */
public interface UsersService extends IService<Users> {

    /**
     * 用户注册
     */
    UserVO register(RegisterDTO registerDTO);

    /**
     * 用户登录
     */
    UserVO login(LoginDTO loginDTO);

    /**
     * 根据用户名查询用户
     */
    Users getByUsername(String username);

    /**
     * 检查用户名是否存在
     */
    boolean checkUsernameExists(String username);

    /**
     * 检查手机号是否存在
     */
    boolean checkPhoneExists(String phone);

    /**
     * 检查邮箱是否存在
     */
    boolean checkEmailExists(String email);

    /**
     * 更新用户资料
     */
    UserVO updateProfile(UpdateProfileDTO updateProfileDTO);

    /**
     * 根据ID获取用户资料
     */
    UserVO getProfileById(Long id);

}