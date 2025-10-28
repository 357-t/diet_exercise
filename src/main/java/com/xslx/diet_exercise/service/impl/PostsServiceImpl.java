package com.xslx.diet_exercise.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xslx.diet_exercise.domain.Posts;
import com.xslx.diet_exercise.service.PostsService;
import com.xslx.diet_exercise.mapper.PostsMapper;
import org.springframework.stereotype.Service;

/**
* @author 27949
* @description 针对表【posts】的数据库操作Service实现
* @createDate 2025-10-23 15:58:09
*/
@Service
public class PostsServiceImpl extends ServiceImpl<PostsMapper, Posts>
    implements PostsService{

}




