//// PostsController.java
//package com.xslx.diet_exercise.controller;
//
//import com.xslx.diet_exercise.common.Result;
//import com.xslx.diet_exercise.domain.Posts;
//import com.xslx.diet_exercise.service.PostsService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@Slf4j
//@RestController
//@RequestMapping("/api/posts")
//@CrossOrigin
//public class PostsController {
//
//    @Autowired
//    private PostsService postsService;
//
//    /**
//     * 发布帖子
//     */
//    @PostMapping("/create")
//    public Result<String> createPost(@RequestBody Posts posts) {
//        try {
//            postsService.createPost(posts);
//            return Result.success("帖子发布成功");
//        } catch (Exception e) {
//            log.error("发布帖子失败", e);
//            return Result.error("发布失败");
//        }
//    }
//
//    /**
//     * 查看所有帖子
//     */
//    @GetMapping("/list")
//    public Result<List<Posts>> listPosts() {
//        try {
//            List<Posts> postsList = postsService.getPostsList();
//            return Result.success(postsList);
//        } catch (Exception e) {
//            log.error("获取帖子列表失败", e);
//            return Result.error("获取失败");
//        }
//    }
//
//    /**
//     * 查看单个帖子
//     */
//    @GetMapping("/{id}")
//    public Result<Posts> getPostById(@PathVariable Long id) {
//        try {
//            Posts post = postsService.getPostDetail(id);
//            if (post == null) {
//                return Result.error("帖子不存在");
//            }
//            return Result.success(post);
//        } catch (Exception e) {
//            log.error("获取帖子详情失败，ID: {}", id, e);
//            return Result.error("获取失败");
//        }
//    }
//
//    /**
//     * 点赞帖子
//     */
//    @PostMapping("/like/{id}")
//    public Result<String> likePost(@PathVariable Long id) {
//        try {
//            postsService.likePost(id);
//            return Result.success("点赞成功");
//        } catch (Exception e) {
//            log.error("点赞帖子失败，ID: {}", id, e);
//            return Result.error("点赞失败");
//        }
//    }
//}