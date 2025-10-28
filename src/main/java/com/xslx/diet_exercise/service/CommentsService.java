package com.xslx.diet_exercise.service;

import cn.hutool.db.Page;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xslx.diet_exercise.domain.Comments;

import java.util.List;

public interface CommentsService extends IService<Comments> {
    
    /**
     * 创建评论
     */
    Comments createComment(Comments comment);
    
    /**
     * 获取帖子的评论列表
     */
    List<Comments> getPostComments(Long postId);
    
    /**
     * 删除评论
     */
    boolean deleteComment(Long id, Long userId);
    
    /**
     * 获取用户评论
     */
    List<Comments> getUserComments(Long userId);



    com.baomidou.mybatisplus.extension.plugins.pagination.Page<Comments> getAdminCommentsList(com.baomidou.mybatisplus.extension.plugins.pagination.Page<Comments> page, QueryWrapper<Comments> queryWrapper);
}