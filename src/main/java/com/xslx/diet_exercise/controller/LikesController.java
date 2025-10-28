package com.xslx.diet_exercise.controller;

import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.service.LikesService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/likes")
public class LikesController {

    @Autowired
    private LikesService likesService;

    /**
     * 点赞/取消点赞
     */
    @PostMapping("/toggle")
    public Result<Map<String, Object>> toggleLike(@RequestBody Map<String, Long> request) {
        try {
            Long userId = request.get("userId");
            Long postId = request.get("postId");
            Long commentId = request.get("commentId");
            
            if (userId == null || userId <= 0) {
                return Result.fail("用户ID无效");
            }
            if ((postId == null || postId <= 0) && (commentId == null || commentId <= 0)) {
                return Result.fail("必须指定帖子ID或评论ID");
            }
            
            Map<String, Object> result = likesService.toggleLike(userId, postId, commentId);
            log.info("点赞操作成功，用户ID: {}, 帖子ID: {}, 评论ID: {}", userId, postId, commentId);
            return Result.success(result);
        } catch (Exception e) {
            log.error("点赞操作异常", e);
            return Result.error("操作失败");
        }
    }

    /**
     * 检查用户是否点赞
     */
    @GetMapping("/check")
    public Result<Boolean> checkLike(
            @RequestParam Long userId,
            @RequestParam(required = false) Long postId,
            @RequestParam(required = false) Long commentId) {
        try {
            if (userId == null || userId <= 0) {
                return Result.fail("用户ID无效");
            }
            
            boolean isLiked = likesService.checkLike(userId, postId, commentId);
            return Result.success(isLiked);
        } catch (Exception e) {
            log.error("检查点赞状态异常", e);
            return Result.error("检查失败");
        }
    }

    /**
     * 获取点赞数量
     */
    @GetMapping("/count")
    public Result<Integer> getLikeCount(
            @RequestParam(required = false) Long postId,
            @RequestParam(required = false) Long commentId) {
        try {
            int count = likesService.getLikeCount(postId, commentId);
            return Result.success(count);

        } catch (Exception e) {
            log.error("获取点赞数量异常", e);
            return Result.error("获取失败");
        }
    }
}