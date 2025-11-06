// AdminCommunityController.java
package com.xslx.diet_exercise.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Comments;
import com.xslx.diet_exercise.domain.Posts;
import com.xslx.diet_exercise.service.CommunityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/admin/community")
@CrossOrigin
public class AdminCommunityController {

    @Autowired
    private CommunityService communityService;

    /**
     * 获取帖子列表（分页 + 条件查询）
     */
    @GetMapping("/posts")
    public Result<IPage<Posts>> getPostsList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) Integer status) {

        try {
            IPage<Posts> postsPage = communityService.getPostsPage(page, size, title, author, status);
            log.info("【Admin】获取帖子列表成功 - 页码:{}, 数量:{}", page, postsPage.getRecords().size());
            return Result.success(postsPage);
        } catch (Exception e) {
            log.error("【Admin】获取帖子列表异常", e);
            return Result.error("获取帖子列表失败");
        }
    }

    /**
     * 获取评论列表（分页 + 条件查询）
     */
    @GetMapping("/comments")
    public Result<IPage<Comments>> getCommentsList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String content,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) Integer status) {

        try {
            IPage<Comments> commentsPage = communityService.getCommentsPage(page, size, content, username, status);
            log.info("【Admin】获取评论列表成功 - 页码:{}, 数量:{}", page, commentsPage.getRecords().size());
            return Result.success(commentsPage);
        } catch (Exception e) {
            log.error("【Admin】获取评论列表异常", e);
            return Result.error("获取评论列表失败");
        }
    }

    /**
     * 更新帖子状态
     */
    @PutMapping("/posts/{id}/status")
    public Result<String> updatePostStatus(@PathVariable Long id, @RequestParam Integer status) {
        try {
            boolean success = communityService.updatePostStatus(id, status);
            return success ? Result.success("状态更新成功") : Result.fail("状态更新失败");
        } catch (Exception e) {
            log.error("【Admin】更新帖子状态异常，ID: {}", id, e);
            return Result.error("状态更新失败");
        }
    }

    /**
     * 更新评论状态
     */
    @PutMapping("/comments/{id}/status")
    public Result<String> updateCommentStatus(@PathVariable Long id, @RequestParam Integer status) {
        try {
            boolean success = communityService.updateCommentStatus(id, status);
            return success ? Result.success("状态更新成功") : Result.fail("状态更新失败");
        } catch (Exception e) {
            log.error("【Admin】更新评论状态异常，ID: {}", id, e);
            return Result.error("状态更新失败");
        }
    }

    /**
     * 获取社区统计信息
     */
    @GetMapping("/stats/overview")
    public Result<Map<String, Object>> getCommunityStats() {
        try {
            Map<String, Object> stats = communityService.getCommunityStats();
            log.info("【Admin】获取社区统计成功: {}", stats);
            return Result.success(stats);
        } catch (Exception e) {
            log.error("【Admin】获取社区统计异常", e);
            return Result.error("获取统计失败");
        }
    }
    @DeleteMapping("/posts/{id}")
    public Result<String> deletePost(@PathVariable Long id) {
        try {
            boolean success = communityService.deletePost(id);
            return success ? Result.success("删除成功") : Result.fail("删除失败");
        } catch (Exception e) {
            log.error("【Admin】删除帖子异常，ID: {}", id, e);
            return Result.error("删除失败");
        }
    }

    /**
     * 删除评论
     */
    @DeleteMapping("/comments/{id}")
    public Result<String> deleteComment(@PathVariable Long id) {
        try {
            boolean success = communityService.deleteComment(id);
            return success ? Result.success("删除成功") : Result.fail("删除失败");
        } catch (Exception e) {
            log.error("【Admin】删除评论异常，ID: {}", id, e);
            return Result.error("删除失败");
        }
    }
}