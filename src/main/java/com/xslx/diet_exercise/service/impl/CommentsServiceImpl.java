//// CommentsServiceImpl.java
//package com.xslx.diet_exercise.service.impl;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//import com.xslx.diet_exercise.domain.Comments;
//import com.xslx.diet_exercise.domain.Posts;
//import com.xslx.diet_exercise.mapper.CommentsMapper;
//import com.xslx.diet_exercise.service.CommentsService;
//import com.xslx.diet_exercise.service.PostsService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Slf4j
//@Service
//public class CommentsServiceImpl extends ServiceImpl<CommentsMapper, Comments> implements CommentsService {
//
//    @Autowired
//    private PostsService postsService;
//
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public void createComment(Comments comments) {
//        comments.setCreatedAt(LocalDateTime.now());
//        comments.setUpdatedAt(LocalDateTime.now());
//        comments.setLikesCount(0);
//        comments.setStatus(1); // 默认正常状态
//
//        this.save(comments);
//
//        // 更新帖子的评论数
//        Posts post = postsService.getById(comments.getPostId());
//        if (post != null) {
//            post.setCommentsCount(post.getCommentsCount() + 1);
//            postsService.updateById(post);
//            log.info("评论发布成功，帖子ID: {}, 评论ID: {}", comments.getPostId(), comments.getId());
//        }
//    }
//
//    @Override
//    public List<Comments> getCommentsByPostId(Long postId) {
//        return this.list(new QueryWrapper<Comments>()
//                .eq("post_id", postId)
//                .eq("status", 1)
//                .orderByAsc("created_at"));
//    }
//
//    @Override
//    public List<Comments> getCommentsList() {
//        return this.list(new QueryWrapper<Comments>()
//                .eq("status", 1)
//                .orderByDesc("created_at"));
//    }
//}