//// CommentsController.java
//package com.xslx.diet_exercise.controller;
//
//import com.xslx.diet_exercise.common.Result;
//import com.xslx.diet_exercise.domain.Comments;
//import com.xslx.diet_exercise.service.CommentsService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@Slf4j
//@RestController
//@RequestMapping("/api/comments")
//@CrossOrigin
//public class CommentsController {
//
//    @Autowired
//    private CommentsService commentsService;
//
//    /**
//     * 发布评论
//     */
//    @PostMapping("/create")
//    public Result<String> createComment(@RequestBody Comments comments) {
//        try {
//            commentsService.createComment(comments);
//            return Result.success("评论发布成功");
//        } catch (Exception e) {
//            log.error("发布评论失败", e);
//            return Result.error("发布失败");
//        }
//    }
//
//    /**
//     * 查看帖子的评论
//     */
//    @GetMapping("/post/{postId}")
//    public Result<List<Comments>> getCommentsByPost(@PathVariable Long postId) {
//        try {
//            List<Comments> comments = commentsService.getCommentsByPostId(postId);
//            return Result.success(comments);
//        } catch (Exception e) {
//            log.error("获取评论列表失败，帖子ID: {}", postId, e);
//            return Result.error("获取失败");
//        }
//    }
//
//    /**
//     * 获取评论列表（所有）
//     */
//    @GetMapping("/list/{postId}")
//    public Result<List<Comments>> getCommentsList(@PathVariable Long postId) {
//        try {
//            List<Comments> comments = commentsService.getCommentsByPostId(postId);
//            return Result.success(comments);
//        } catch (Exception e) {
//            log.error("获取评论列表失败，帖子ID: {}", postId, e);
//            return Result.error("获取失败");
//        }
//    }
//}