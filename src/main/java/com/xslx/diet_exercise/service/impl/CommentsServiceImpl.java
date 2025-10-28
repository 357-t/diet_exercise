package com.xslx.diet_exercise.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xslx.diet_exercise.domain.Comments;
import com.xslx.diet_exercise.service.CommentsService;
import com.xslx.diet_exercise.mapper.CommentsMapper;
import org.springframework.stereotype.Service;

/**
* @author 27949
* @description 针对表【comments】的数据库操作Service实现
* @createDate 2025-10-23 15:58:09
*/
@Service
public class CommentsServiceImpl extends ServiceImpl<CommentsMapper, Comments>
    implements CommentsService{

}




