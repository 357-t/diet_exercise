package com.xslx.diet_exercise.controller;

import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Comments;
import com.xslx.diet_exercise.service.CommentsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/comments")
public class CommentsController {

    @Autowired
    private CommentsService commentsService;

    /**
     * 发布评论
     */
    @PostMapping("/create")
    public Result<Comments> createComment(@RequestBody Comments comment) {
        try {
            if (comment.getPostId() == null || comment.getPostId() <= 0) {
                return Result.fail("帖子ID无效");
            }
            if (comment.getContent() == null || comment.getContent().trim().isEmpty()) {
                return Result.fail("评论内容不能为空");
            }
            
            Comments savedComment = commentsService.createComment(comment);
            log.info("评论发布成功，ID: {}, 帖子ID: {}", savedComment.getId(), comment.getPostId());
            return Result.success(savedComment);
        } catch (Exception e) {
            log.error("发布评论异常", e);
            return Result.error("发布评论失败");
        }
    }

    /**
     * 获取帖子的评论列表
     */
    @GetMapping("/post/{postId}")
    public Result<List<Comments>> getPostComments(@PathVariable Long postId) {
        try {
            if (postId == null || postId <= 0) {
                return Result.fail("帖子ID无效");
            }
            
            List<Comments> comments = commentsService.getPostComments(postId);
            log.info("获取帖子评论成功，帖子ID: {}, 数量: {}", postId, comments.size());
            return Result.success(comments);
        } catch (Exception e) {
            log.error("获取帖子评论异常，帖子ID: {}", postId, e);
            return Result.error("获取评论失败");
        }
    }

    /**
     * 删除评论
     */
    @DeleteMapping("/delete/{id}")
    public Result<String> deleteComment(@PathVariable Long id, @RequestParam Long userId) {
        try {
            if (id == null || id <= 0) {
                return Result.fail("评论ID无效");
            }
            
            boolean success = commentsService.deleteComment(id, userId);
            if (success) {
                log.info("删除评论成功，ID: {}", id);
                return Result.success("删除成功");
            } else {
                return Result.fail("删除失败，评论不存在或无权操作");
            }
        } catch (Exception e) {
            log.error("删除评论异常，ID: {}", id, e);
            return Result.error("删除失败");
        }
    }
}