// CommunityController.java
package com.xslx.diet_exercise.controller.user;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Comments;
import com.xslx.diet_exercise.domain.Likes;
import com.xslx.diet_exercise.domain.Posts;
import com.xslx.diet_exercise.service.CommunityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/community")
@CrossOrigin
public class CommunityController {

    @Autowired
    private CommunityService communityService;

    // ==================== 帖子相关接口 ====================

    /**
     * 发布帖子
     */
    @PostMapping("/posts")
    public Result<Posts> createPost(@RequestBody Posts posts) {
        try {
            Posts result = communityService.createPost(posts);
            return Result.success("帖子发布成功", result);
        } catch (Exception e) {
            log.error("发布帖子失败", e);
            return Result.error("发布失败");
        }
    }

    /**
     * 获取帖子列表
     */
    @GetMapping("/posts")
    public Result<List<Posts>> getPostsList() {
        try {
            List<Posts> postsList = communityService.getPostsList();
            return Result.success(postsList);
        } catch (Exception e) {
            log.error("获取帖子列表失败", e);
            return Result.error("获取失败");
        }
    }

    /**
     * 获取帖子详情
     */
    @GetMapping("/posts/{id}")
    public Result<Posts> getPostDetail(@PathVariable Long id) {
        try {
            Posts post = communityService.getPostDetail(id);
            if (post == null) {
                return Result.error("帖子不存在");
            }
            return Result.success(post);
        } catch (Exception e) {
            log.error("获取帖子详情失败，ID: {}", id, e);
            return Result.error("获取失败");
        }
    }

    /**
     * 删除帖子
     */
    @DeleteMapping("/posts/{id}")
    public Result<String> deletePost(@PathVariable Long id) {
        try {
            boolean success = communityService.deletePost(id);
            if (success) {
                return Result.success("帖子删除成功");
            } else {
                return Result.error("帖子删除失败");
            }
        } catch (Exception e) {
            log.error("删除帖子失败，ID: {}", id, e);
            return Result.error("删除失败");
        }
    }

    // ==================== 评论相关接口 ====================

    /**
     * 发布评论
     */
    @PostMapping("/comments")
    public Result<Comments> createComment(@RequestBody Comments comments) {
        try {
            Comments result = communityService.createComment(comments);
            return Result.success("评论发布成功", result);
        } catch (Exception e) {
            log.error("发布评论失败", e);
            return Result.error("发布失败");
        }
    }

    /**
     * 获取帖子的评论列表
     */
    @GetMapping("/posts/{postId}/comments")
    public Result<List<Comments>> getCommentsByPost(@PathVariable Long postId) {
        try {
            List<Comments> comments = communityService.getCommentsByPostId(postId);
            return Result.success(comments);
        } catch (Exception e) {
            log.error("获取评论列表失败，帖子ID: {}", postId, e);
            return Result.error("获取失败");
        }
    }

    /**
     * 删除评论
     */
    @DeleteMapping("/comments/{id}")
    public Result<String> deleteComment(@PathVariable Long id) {
        try {
            boolean success = communityService.deleteComment(id);
            if (success) {
                return Result.success("评论删除成功");
            } else {
                return Result.error("评论删除失败");
            }
        } catch (Exception e) {
            log.error("删除评论失败，ID: {}", id, e);
            return Result.error("删除失败");
        }
    }

    // ==================== 点赞相关接口 ====================

    /**
     * 点赞或取消点赞
     */
    @PostMapping("/likes/toggle")
    public Result<Map<String, Object>> toggleLike(@RequestBody Likes like) {
        try {
            Map<String, Object> result = communityService.toggleLike(like);
            return Result.success(result);
        } catch (Exception e) {
            log.error("点赞操作失败", e);
            return Result.error("操作失败");
        }
    }

    /**
     * 检查用户是否点赞
     */
    @GetMapping("/likes/check")
    public Result<Boolean> checkUserLike(
            @RequestParam Long userId,
            @RequestParam(required = false) Long postId,
            @RequestParam(required = false) Long commentId) {
        try {
            boolean hasLiked = communityService.checkUserLike(userId, postId, commentId);
            return Result.success(hasLiked);
        } catch (Exception e) {
            log.error("检查点赞状态失败", e);
            return Result.error("检查失败");
        }
    }

    // ==================== 统计接口 ====================

    /**
     * 获取社区统计信息
     */
    @GetMapping("/stats")
    public Result<Map<String, Object>> getCommunityStats() {
        try {
            Map<String, Object> stats = communityService.getCommunityStats();
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取社区统计失败", e);
            return Result.error("获取统计失败");
        }
    }
}