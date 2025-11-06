//// CommentsService.java
//package com.xslx.diet_exercise.service;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.extension.service.IService;
//import com.xslx.diet_exercise.domain.Comments;
//
//import java.util.List;
//
//public interface CommentsService extends IService<Comments> {
//
//    /**
//     * 发布评论
//     */
//    void createComment(Comments comments);
//
//    /**
//     * 获取帖子的评论列表
//     */
//    List<Comments> getCommentsByPostId(Long postId);
//
//    /**
//     * 获取评论列表（所有）
//     */
//    List<Comments> getCommentsList();
//}