//// PostsServiceImpl.java
//package com.xslx.diet_exercise.service.impl;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//import com.xslx.diet_exercise.domain.Comments;
//import com.xslx.diet_exercise.domain.Likes;
//import com.xslx.diet_exercise.domain.Posts;
//import com.xslx.diet_exercise.mapper.CommentsMapper;
//import com.xslx.diet_exercise.mapper.LikesMapper;
//import com.xslx.diet_exercise.mapper.PostsMapper;
//import com.xslx.diet_exercise.service.CommentsService;
//import com.xslx.diet_exercise.service.LikesService;
//import com.xslx.diet_exercise.service.PostsService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.File;
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.util.*;
//
//@Slf4j
//@Service
//public class PostsServiceImpl extends ServiceImpl<PostsMapper, Posts> implements PostsService {
//
//    @Autowired
//    private CommentsService commentsService;
//
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public void createPost(Posts posts) {
//        posts.setCreatedAt(LocalDateTime.now());
//        posts.setUpdatedAt(LocalDateTime.now());
//        posts.setLikesCount(0);
//        posts.setCommentsCount(0);
//        posts.setViewsCount(0);
//        posts.setStatus(1); // 默认正常状态
//
//        this.save(posts);
//        log.info("帖子发布成功，ID: {}", posts.getId());
//    }
//
//    @Override
//    public List<Posts> getPostsList() {
//        return this.list(new QueryWrapper<Posts>()
//                .eq("status", 1)
//                .orderByDesc("created_at"));
//    }
//
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public Posts getPostDetail(Long id) {
//        Posts post = this.getById(id);
//        if (post != null) {
//            // 增加浏览量
//            post.setViewsCount(post.getViewsCount() + 1);
//            this.updateById(post);
//            log.info("帖子浏览数更新，ID: {}, 当前浏览数: {}", id, post.getViewsCount());
//        }
//        return post;
//    }
//
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public void likePost(Long id) {
//        Posts post = this.getById(id);
//        if (post != null) {
//            post.setLikesCount(post.getLikesCount() + 1);
//            this.updateById(post);
//            log.info("帖子点赞成功，ID: {}, 当前点赞数: {}", id, post.getLikesCount());
//        }
//    }
//
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public void updatePostViews(Long id) {
//        Posts post = this.getById(id);
//        if (post != null) {
//            post.setViewsCount(post.getViewsCount() + 1);
//            this.updateById(post);
//        }
//    }
//}