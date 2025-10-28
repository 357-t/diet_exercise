package com.xslx.diet_exercise.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xslx.diet_exercise.domain.Users;
import com.xslx.diet_exercise.dto.LoginDTO;
import com.xslx.diet_exercise.dto.RegisterDTO;
import com.xslx.diet_exercise.dto.UpdateProfileDTO;
import com.xslx.diet_exercise.mapper.UsersMapper;
import com.xslx.diet_exercise.service.UsersService;
import com.xslx.diet_exercise.vo.UserVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.util.Date;

@Slf4j
@Service
public class UsersServiceImpl extends ServiceImpl<UsersMapper, Users>
        implements UsersService{

    @Override
    public UserVO register(RegisterDTO registerDTO) {
        // 1. 数据校验
        validateRegisterData(registerDTO);

        // 2. 检查用户名、手机号、邮箱是否已存在
        if (checkUsernameExists(registerDTO.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }
        if (StringUtils.hasText(registerDTO.getPhone()) && checkPhoneExists(registerDTO.getPhone())) {
            throw new RuntimeException("手机号已存在");
        }
        if (StringUtils.hasText(registerDTO.getEmail()) && checkEmailExists(registerDTO.getEmail())) {
            throw new RuntimeException("邮箱已存在");
        }

        // 3. 密码加密
        String encryptedPassword = DigestUtils.md5DigestAsHex(registerDTO.getPassword().getBytes());

        // 4. 创建用户
        Users user = new Users();
        BeanUtils.copyProperties(registerDTO, user);
        user.setPassword(encryptedPassword);
        user.setCreatedAt(new Date());
        user.setUpdatedAt(new Date());
        user.setStatus(1); // 正常状态
        user.setIsAdmin(0); // 普通用户

        // 5. 保存用户
        boolean success = save(user);
        if (!success) {
            throw new RuntimeException("注册失败，请稍后重试");
        }

        // 6. 返回用户信息
        return convertToVO(user);
    }

    @Override
    public UserVO login(LoginDTO loginDTO) {
        // 1. 参数校验
        if (!StringUtils.hasText(loginDTO.getUsername()) || !StringUtils.hasText(loginDTO.getPassword())) {
            throw new RuntimeException("用户名和密码不能为空");
        }

        // 2. 查询用户
        Users user = getByUsername(loginDTO.getUsername());
        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 3. 检查用户状态
        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用，请联系管理员");
        }

        // 4. 验证密码
        String encryptedPassword = DigestUtils.md5DigestAsHex(loginDTO.getPassword().getBytes());
        if (!encryptedPassword.equals(user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 5. 更新最后登录时间
        user.setUpdatedAt(new Date());
        updateById(user);

        log.info("用户登录成功: {}", loginDTO.getUsername());
        return convertToVO(user);
    }

    @Override
    public UserVO updateProfile(UpdateProfileDTO updateProfileDTO) {
        // 1. 查询用户
        Users user = getById(updateProfileDTO.getId());
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 2. 检查手机号和邮箱是否被其他用户使用
        if (StringUtils.hasText(updateProfileDTO.getPhone()) && 
            !updateProfileDTO.getPhone().equals(user.getPhone())) {
            if (checkPhoneExists(updateProfileDTO.getPhone())) {
                throw new RuntimeException("手机号已被其他用户使用");
            }
        }

        if (StringUtils.hasText(updateProfileDTO.getEmail()) && 
            !updateProfileDTO.getEmail().equals(user.getEmail())) {
            if (checkEmailExists(updateProfileDTO.getEmail())) {
                throw new RuntimeException("邮箱已被其他用户使用");
            }
        }

        // 3. 更新用户信息
        if (StringUtils.hasText(updateProfileDTO.getPhone())) {
            user.setPhone(updateProfileDTO.getPhone());
        }
        if (StringUtils.hasText(updateProfileDTO.getEmail())) {
            user.setEmail(updateProfileDTO.getEmail());
        }
        if (updateProfileDTO.getGender() != null) {
            user.setGender(updateProfileDTO.getGender());
        }
        if (updateProfileDTO.getBirthDate() != null) {
            user.setBirthDate(updateProfileDTO.getBirthDate());
        }
        if (updateProfileDTO.getHeight() != null) {
            user.setHeight(updateProfileDTO.getHeight());
        }
        if (StringUtils.hasText(updateProfileDTO.getAvatarUrl())) {
            user.setAvatarUrl(updateProfileDTO.getAvatarUrl());
        }
        if (StringUtils.hasText(updateProfileDTO.getBio())) {
            user.setBio(updateProfileDTO.getBio());
        }

        user.setUpdatedAt(new Date());

        // 4. 保存更新
        boolean success = updateById(user);
        if (!success) {
            throw new RuntimeException("更新资料失败");
        }

        log.info("用户资料更新成功: {}", user.getUsername());
        return convertToVO(user);
    }

    @Override
    public UserVO getProfileById(Long id) {
        Users user = getById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        return convertToVO(user);
    }

    @Override
    public Users getByUsername(String username) {
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        return getOne(queryWrapper);
    }

    @Override
    public boolean checkUsernameExists(String username) {
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        return count(queryWrapper) > 0;
    }

    @Override
    public boolean checkPhoneExists(String phone) {
        if (!StringUtils.hasText(phone)) {
            return false;
        }
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("phone", phone);
        return count(queryWrapper) > 0;
    }

    @Override
    public boolean checkEmailExists(String email) {
        if (!StringUtils.hasText(email)) {
            return false;
        }
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("email", email);
        return count(queryWrapper) > 0;
    }

    /**
     * 注册数据校验
     */
    private void validateRegisterData(RegisterDTO registerDTO) {
        if (!registerDTO.getPassword().equals(registerDTO.getConfirmPassword())) {
            throw new RuntimeException("两次输入的密码不一致");
        }

        if (!StringUtils.hasText(registerDTO.getPhone()) && !StringUtils.hasText(registerDTO.getEmail())) {
            throw new RuntimeException("手机号和邮箱至少填写一个");
        }
    }

    /**
     * 转换为VO对象
     */
    private UserVO convertToVO(Users user) {
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        return userVO;
    }
}