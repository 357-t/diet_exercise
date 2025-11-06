//// LikesService.java
//package com.xslx.diet_exercise.service;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.extension.service.IService;
//import com.xslx.diet_exercise.domain.Likes;
//
//import java.util.List;
//import java.util.Map;
//
//public interface LikesService extends IService<Likes> {
//
//    /**
//     * 点赞或取消点赞
//     */
//    Map<String, Object> toggleLike(Likes like);
//
//    /**
//     * 检查用户是否点赞
//     */
//    boolean checkUserLike(Long userId, Long postId, Long commentId);
//}