//// PostsService.java
//package com.xslx.diet_exercise.service;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.IService;
//import com.xslx.diet_exercise.domain.Posts;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.util.List;
//import java.util.Map;
//
//public interface PostsService extends IService<Posts> {
//
//    /**
//     * 发布帖子
//     */
//    void createPost(Posts posts);
//
//    /**
//     * 获取帖子列表
//     */
//    List<Posts> getPostsList();
//
//    /**
//     * 查看帖子详情并增加浏览量
//     */
//    Posts getPostDetail(Long id);
//
//    /**
//     * 点赞帖子
//     */
//    void likePost(Long id);
//
//    /**
//     * 更新帖子浏览量
//     */
//    void updatePostViews(Long id);
//}