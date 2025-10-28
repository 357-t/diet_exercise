package com.xslx.diet_exercise.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Comments;
import com.xslx.diet_exercise.domain.Posts;
import com.xslx.diet_exercise.service.CommentsService;
import com.xslx.diet_exercise.service.LikesService;
import com.xslx.diet_exercise.service.PostsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/posts")
public class PostsController {

    @Autowired
    private PostsService postsService;
    @Autowired
    private CommentsService commentsService;

    @Autowired
    private LikesService likesService;
    /**
     * 发布帖子（支持图片上传）
     */
    /**
     * 发布帖子（支持图片上传）
     */
    @PostMapping("/create")
    public Result<Posts> createPost(
            @RequestParam String title,
            @RequestParam String content,
            @RequestParam String category,
            @RequestParam Long userId,
            @RequestParam String userName,
            @RequestParam(required = false) MultipartFile[] images) {
        try {
            if (title == null || title.trim().isEmpty()) {
                return Result.fail("帖子标题不能为空");
            }
            if (content == null || content.trim().isEmpty()) {
                return Result.fail("帖子内容不能为空");
            }

            Posts post = new Posts();
            post.setTitle(title);
            post.setContent(content);
            post.setCategory(category);
            post.setUserId(userId);
            post.setUserName(userName);
            post.setLikesCount(0);
            post.setCommentsCount(0);
            post.setViewsCount(0);
            post.setStatus(1);

            Posts savedPost = postsService.createPost(post, images);
            log.info("帖子发布成功，ID: {}, 用户: {}", savedPost.getId(), userName);
            return Result.success(savedPost);
        } catch (IllegalArgumentException e) {
            log.warn("发布帖子参数错误: {}", e.getMessage());
            return Result.fail(e.getMessage());
        } catch (Exception e) {
            log.error("发布帖子异常", e);
            return Result.error("发布失败，请稍后重试");
        }

    }

    /**
     * 获取帖子列表（分页）
     */
    @GetMapping("/list")
    public Result<List<Posts>> getPostsList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String category) {
        try {
            List<Posts> posts = postsService.getPostsList(page, size, category);
            log.info("获取帖子列表成功，页码: {}, 数量: {}", page, posts.size());
            return Result.success(posts);
        } catch (Exception e) {
            log.error("获取帖子列表异常", e);
            return Result.error("获取帖子列表失败");
        }
    }

    /**
     * 获取帖子详情
     */
    @GetMapping("/detail/{id}")
    public Result<Posts> getPostDetail(@PathVariable Long id) {
        try {
            if (id == null || id <= 0) {
                return Result.fail("帖子ID无效");
            }
            
            Posts post = postsService.getPostDetail(id);
            if (post == null) {
                return Result.fail("帖子不存在");
            }
            
            log.info("获取帖子详情成功，ID: {}", id);
            return Result.success(post);
        } catch (Exception e) {
            log.error("获取帖子详情异常，ID: {}", id, e);
            return Result.error("获取帖子详情失败");
        }
    }

    /**
     * 获取用户发布的帖子
     */
    @GetMapping("/user/{userId}")
    public Result<List<Posts>> getUserPosts(@PathVariable Long userId) {
        try {
            if (userId == null || userId <= 0) {
                return Result.fail("用户ID无效");
            }
            
            List<Posts> posts = postsService.getUserPosts(userId);
            log.info("获取用户帖子成功，用户ID: {}, 数量: {}", userId, posts.size());
            return Result.success(posts);
        } catch (Exception e) {
            log.error("获取用户帖子异常，用户ID: {}", userId, e);
            return Result.error("获取用户帖子失败");
        }
    }

    /**
     * 删除帖子
     */
    @DeleteMapping("/delete/{id}")
    public Result<String> deletePost(@PathVariable Long id, @RequestParam Long userId) {
        try {
            if (id == null || id <= 0) {
                return Result.fail("帖子ID无效");
            }
            
            boolean success = postsService.deletePost(id, userId);
            if (success) {
                log.info("删除帖子成功，ID: {}", id);
                return Result.success("删除成功");
            } else {
                return Result.fail("删除失败，帖子不存在或无权操作");
            }
        } catch (Exception e) {
            log.error("删除帖子异常，ID: {}", id, e);
            return Result.error("删除失败");
        }
    }

    /**
     * 更新帖子
     */
    @PutMapping("/update")
    public Result<Posts> updatePost(@RequestBody Posts post) {
        try {
            if (post.getId() == null || post.getId() <= 0) {
                return Result.fail("帖子ID无效");
            }
            
            Posts updatedPost = postsService.updatePost(post);
            log.info("更新帖子成功，ID: {}", post.getId());
            return Result.success(updatedPost);
        } catch (Exception e) {
            log.error("更新帖子异常", e);
            return Result.error("更新失败");
        }
    }
    /**
     * 获取社区统计
     */
    /**
     * 获取社区统计
     */
//    @GetMapping("/stats")
//    public Result<Map<String, Object>> getCommunityStats() {
//        try {
//            Map<String, Object> stats = new HashMap<>();
//
//            // 总帖子数
//            QueryWrapper<Posts> postWrapper = new QueryWrapper<>();
//            postWrapper.eq("status", 1);
//            long totalPosts = postsService.count(postWrapper);
//            stats.put("totalPosts", (int) totalPosts);
//
//            // 总评论数
//            QueryWrapper<Comments> commentWrapper = new QueryWrapper<>();
//            commentWrapper.eq("status", 1);
//            long totalComments = commentsService.count(commentWrapper);
//            stats.put("totalComments", (int) totalComments);
//
//            // 总点赞数
//            long totalLikes = likesService.count();
//            stats.put("totalLikes", (int) totalLikes);
//
//            // 互动率（简单计算：点赞+评论）/帖子数 * 100
//            double engagementRate = totalPosts > 0 ?
//                    (double) (totalLikes + totalComments) / totalPosts * 100 : 0;
//            stats.put("engagementRate", String.format("%.1f%%", engagementRate));
//
//            log.info("获取社区统计成功: {}", stats);
//            return Result.success(stats);
//        } catch (Exception e) {
//            log.error("获取社区统计异常", e);
//            return Result.error("获取统计失败");
//        }
//    }
    /**
     * 获取社区统计
     */
    @GetMapping("/stats")
    public Result<Map<String, Object>> getCommunityStats() {
        try {
            Map<String, Object> stats = postsService.getCommunityStats();
            log.info("获取社区统计成功: {}", stats);
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取社区统计异常", e);
            return Result.error("获取统计失败");
        }
    }

}