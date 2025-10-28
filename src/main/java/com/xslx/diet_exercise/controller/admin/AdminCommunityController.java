package com.xslx.diet_exercise.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.Comments;
import com.xslx.diet_exercise.domain.Likes;
import com.xslx.diet_exercise.domain.Posts;
import com.xslx.diet_exercise.service.CommentsService;
import com.xslx.diet_exercise.service.LikesService;
import com.xslx.diet_exercise.service.PostsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/admin/community")
public class AdminCommunityController {

    @Autowired
    private PostsService postsService;

    @Autowired
    private CommentsService commentsService;

    @Autowired
    private LikesService likesService;

    /**
     * 获取帖子列表（管理端）
     */
    @GetMapping("/posts")
    public Result<Map<String, Object>> getPostsList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer status) {
        try {
            Page<Posts> pageParam = new Page<>(page, size);
            QueryWrapper<Posts> queryWrapper = new QueryWrapper<>();
            
            // 构建查询条件
            if (title != null && !title.trim().isEmpty()) {
                queryWrapper.like("title", title);
            }
            if (category != null && !category.trim().isEmpty()) {
                queryWrapper.eq("category", category);
            }
            if (status != null) {
                queryWrapper.eq("status", status);
            }
            
            queryWrapper.orderByDesc("created_at");
            
            Page<Posts> postsPage = postsService.page(pageParam, queryWrapper);
            
            Map<String, Object> result = new HashMap<>();
            result.put("list", postsPage.getRecords());
            result.put("total", postsPage.getTotal());
            result.put("page", page);
            result.put("size", size);
            result.put("pages", postsPage.getPages());
            
            log.info("管理端获取帖子列表成功，页码: {}, 数量: {}", page, postsPage.getRecords().size());
            return Result.success(result);
        } catch (Exception e) {
            log.error("管理端获取帖子列表异常", e);
            return Result.error("获取帖子列表失败");
        }
    }

    /**
     * 获取帖子详情（管理端）
     */
    @GetMapping("/posts/{id}")
    public Result<Posts> getPostDetail(@PathVariable Long id) {
        try {
            if (id == null || id <= 0) {
                return Result.fail("帖子ID无效");
            }
            
            Posts post = postsService.getById(id);
            if (post == null) {
                return Result.fail("帖子不存在");
            }
            
            log.info("管理端获取帖子详情成功，ID: {}", id);
            return Result.success(post);
        } catch (Exception e) {
            log.error("管理端获取帖子详情异常，ID: {}", id, e);
            return Result.error("获取帖子详情失败");
        }
    }

    /**
     * 更新帖子状态（审核/禁用等）
     */
    @PutMapping("/posts/{id}/status")
    public Result<String> updatePostStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> request) {
        try {
            Integer status = request.get("status");
            if (id == null || id <= 0) {
                return Result.fail("帖子ID无效");
            }
            if (status == null || (status != 0 && status != 1)) {
                return Result.fail("状态值无效");
            }
            
            Posts post = postsService.getById(id);
            if (post == null) {
                return Result.fail("帖子不存在");
            }
            
            post.setStatus(status);
            boolean success = postsService.updateById(post);
            
            if (success) {
                String action = status == 1 ? "启用" : "禁用";
                log.info("管理端{}帖子成功，ID: {}", action, id);
                return Result.success(action + "成功");
            } else {
                return Result.fail("操作失败");
            }
        } catch (Exception e) {
            log.error("管理端更新帖子状态异常，ID: {}", id, e);
            return Result.error("操作失败");
        }
    }

    /**
     * 删除帖子（管理端硬删除）
     */
    @DeleteMapping("/posts/{id}")
    public Result<String> deletePost(@PathVariable Long id) {
        try {
            if (id == null || id <= 0) {
                return Result.fail("帖子ID无效");
            }
            
            boolean success = postsService.removeById(id);
            if (success) {
                log.info("管理端删除帖子成功，ID: {}", id);
                return Result.success("删除成功");
            } else {
                return Result.fail("删除失败，帖子不存在");
            }
        } catch (Exception e) {
            log.error("管理端删除帖子异常，ID: {}", id, e);
            return Result.error("删除失败");
        }
    }

    /**
     * 获取评论列表（管理端）
     */
    @GetMapping("/comments")
    public Result<Map<String, Object>> getCommentsList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long postId,
            @RequestParam(required = false) String content,
            @RequestParam(required = false) Integer status) {
        try {
            Page<Comments> pageParam = new Page<>(page, size);
            QueryWrapper<Comments> queryWrapper = new QueryWrapper<>();
            
            // 构建查询条件
            if (postId != null) {
                queryWrapper.eq("post_id", postId);
            }
            if (content != null && !content.trim().isEmpty()) {
                queryWrapper.like("content", content);
            }
            if (status != null) {
                queryWrapper.eq("status", status);
            }
            
            queryWrapper.orderByDesc("created_at");
            
            Page<Comments> commentsPage = commentsService.page(pageParam, queryWrapper);
            
            Map<String, Object> result = new HashMap<>();
            result.put("list", commentsPage.getRecords());
            result.put("total", commentsPage.getTotal());
            result.put("page", page);
            result.put("size", size);
            result.put("pages", commentsPage.getPages());
            
            log.info("管理端获取评论列表成功，页码: {}, 数量: {}", page, commentsPage.getRecords().size());
            return Result.success(result);
        } catch (Exception e) {
            log.error("管理端获取评论列表异常", e);
            return Result.error("获取评论列表失败");
        }
    }

    /**
     * 更新评论状态（审核/禁用等）
     */
    @PutMapping("/comments/{id}/status")
    public Result<String> updateCommentStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> request) {
        try {
            Integer status = request.get("status");
            if (id == null || id <= 0) {
                return Result.fail("评论ID无效");
            }
            if (status == null || (status != 0 && status != 1)) {
                return Result.fail("状态值无效");
            }
            
            Comments comment = commentsService.getById(id);
            if (comment == null) {
                return Result.fail("评论不存在");
            }
            
            comment.setStatus(status);
            boolean success = commentsService.updateById(comment);
            
            if (success) {
                String action = status == 1 ? "启用" : "禁用";
                log.info("管理端{}评论成功，ID: {}", action, id);
                return Result.success(action + "成功");
            } else {
                return Result.fail("操作失败");
            }
        } catch (Exception e) {
            log.error("管理端更新评论状态异常，ID: {}", id, e);
            return Result.error("操作失败");
        }
    }

    /**
     * 删除评论（管理端硬删除）
     */
    @DeleteMapping("/comments/{id}")
    public Result<String> deleteComment(@PathVariable Long id) {
        try {
            if (id == null || id <= 0) {
                return Result.fail("评论ID无效");
            }
            
            boolean success = commentsService.removeById(id);
            if (success) {
                log.info("管理端删除评论成功，ID: {}", id);
                return Result.success("删除成功");
            } else {
                return Result.fail("删除失败，评论不存在");
            }
        } catch (Exception e) {
            log.error("管理端删除评论异常，ID: {}", id, e);
            return Result.error("删除失败");
        }
    }

    /**
     * 获取点赞统计信息
     */
    @GetMapping("/likes/stats")
    public Result<Map<String, Object>> getLikesStats(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        try {
            Map<String, Object> stats = new HashMap<>();
            
            // 总点赞数
            QueryWrapper<Likes> totalWrapper = new QueryWrapper<>();
            long totalLikes = likesService.count(totalWrapper);
            stats.put("totalLikes", totalLikes);
            
            // 帖子点赞数
            QueryWrapper<Likes> postLikesWrapper = new QueryWrapper<>();
            postLikesWrapper.isNotNull("post_id");
            long postLikes = likesService.count(postLikesWrapper);
            stats.put("postLikes", postLikes);
            
            // 评论点赞数
            QueryWrapper<Likes> commentLikesWrapper = new QueryWrapper<>();
            commentLikesWrapper.isNotNull("comment_id");
            long commentLikes = likesService.count(commentLikesWrapper);
            stats.put("commentLikes", commentLikes);
            
            // 今日点赞数（需要根据created_at字段统计）
            QueryWrapper<Likes> todayWrapper = new QueryWrapper<>();
            todayWrapper.apply("DATE(created_at) = CURDATE()");
            long todayLikes = likesService.count(todayWrapper);
            stats.put("todayLikes", todayLikes);
            
            log.info("管理端获取点赞统计成功");
            return Result.success(stats);
        } catch (Exception e) {
            log.error("管理端获取点赞统计异常", e);
            return Result.error("获取统计失败");
        }
    }

    /**
     * 获取热门帖子（按点赞数排序）
     */
    @GetMapping("/posts/popular")
    public Result<List<Posts>> getPopularPosts(
            @RequestParam(defaultValue = "10") Integer topN) {
        try {
            QueryWrapper<Posts> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("status", 1);
            queryWrapper.orderByDesc("likes_count");
            queryWrapper.last("LIMIT " + topN);
            
            List<Posts> popularPosts = postsService.list(queryWrapper);
            
            log.info("管理端获取热门帖子成功，数量: {}", popularPosts.size());
            return Result.success(popularPosts);
        } catch (Exception e) {
            log.error("管理端获取热门帖子异常", e);
            return Result.error("获取热门帖子失败");
        }
    }

    /**
     * 获取社区整体统计
     */
    @GetMapping("/stats/overview")
    public Result<Map<String, Object>> getCommunityOverview() {
        try {
            Map<String, Object> overview = new HashMap<>();
            
            // 帖子统计
            QueryWrapper<Posts> postWrapper = new QueryWrapper<>();
            long totalPosts = postsService.count(postWrapper);
            overview.put("totalPosts", totalPosts);
            
            QueryWrapper<Posts> activePostWrapper = new QueryWrapper<>();
            activePostWrapper.eq("status", 1);
            long activePosts = postsService.count(activePostWrapper);
            overview.put("activePosts", activePosts);
            
            // 评论统计
            QueryWrapper<Comments> commentWrapper = new QueryWrapper<>();
            long totalComments = commentsService.count(commentWrapper);
            overview.put("totalComments", totalComments);
            
            QueryWrapper<Comments> activeCommentWrapper = new QueryWrapper<>();
            activeCommentWrapper.eq("status", 1);
            long activeComments = commentsService.count(activeCommentWrapper);
            overview.put("activeComments", activeComments);
            
            // 点赞统计
            QueryWrapper<Likes> likesWrapper = new QueryWrapper<>();
            long totalLikes = likesService.count(likesWrapper);
            overview.put("totalLikes", totalLikes);
            
            // 计算互动率
            double engagementRate = activePosts > 0 ? 
                    (double) (totalLikes + activeComments) / activePosts : 0;
            overview.put("engagementRate", String.format("%.2f", engagementRate));
            
            log.info("管理端获取社区概览统计成功");
            return Result.success(overview);
        } catch (Exception e) {
            log.error("管理端获取社区概览统计异常", e);
            return Result.error("获取统计失败");
        }
    }
}