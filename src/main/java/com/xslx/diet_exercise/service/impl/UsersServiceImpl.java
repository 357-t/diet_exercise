package com.xslx.diet_exercise.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xslx.diet_exercise.domain.Users;
import com.xslx.diet_exercise.service.UsersService;
import com.xslx.diet_exercise.mapper.UsersMapper;
import org.springframework.stereotype.Service;

/**
* @author 27949
* @description 针对表【users】的数据库操作Service实现
* @createDate 2025-10-23 15:58:09
*/
@Service
public class UsersServiceImpl extends ServiceImpl<UsersMapper, Users>
    implements UsersService{

}




