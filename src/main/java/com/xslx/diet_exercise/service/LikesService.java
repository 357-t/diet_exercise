package com.xslx.diet_exercise.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xslx.diet_exercise.domain.Likes;

import java.util.List;
import java.util.Map;

public interface LikesService extends IService<Likes> {

    /**
     * 点赞/取消点赞
     */
    Map<String, Object> toggleLike(Long userId, Long postId, Long commentId);

    /**
     * 检查用户是否点赞
     */
    boolean checkLike(Long userId, Long postId, Long commentId);

    /**
     * 获取点赞数量
     */
    int getLikeCount(Long postId, Long commentId);

    List<Likes> getUserLikes(Long userId);

    /**
     * 获取用户点赞列表
     */
//    java.util.List<Likes> getUserLikes(Long userId);
    long count(QueryWrapper<Likes> wrapper);
}