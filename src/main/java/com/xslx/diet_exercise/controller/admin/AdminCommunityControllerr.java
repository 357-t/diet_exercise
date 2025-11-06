//package com.xslx.diet_exercise.controller.admin;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.xslx.diet_exercise.common.Result;
//import com.xslx.diet_exercise.domain.Comments;
//import com.xslx.diet_exercise.domain.Posts;
//import com.xslx.diet_exercise.service.CommentsService;
//import com.xslx.diet_exercise.service.PostsService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Slf4j
//@RestController
//@RequestMapping("/admin/community")
//@CrossOrigin
//public class AdminCommunityController {
//
//    @Autowired
//    private PostsService postsService;
//
//    @Autowired
//    private CommentsService commentsService;
//
//    /**
//     * ✅ 获取帖子列表（分页 + 条件查询）
//     */
//    @GetMapping("/posts")
//    public Result<IPage<Posts>> getPostsList(
//            @RequestParam(defaultValue = "1") Integer page,
//            @RequestParam(defaultValue = "10") Integer size,
//            @RequestParam(required = false) String title,
//            @RequestParam(required = false) String author,
//            @RequestParam(required = false) Integer status) {
//
//        try {
//            Page<Posts> pageParam = new Page<>(page, size);
//            QueryWrapper<Posts> queryWrapper = new QueryWrapper<>();
//
//            if (title != null && !title.trim().isEmpty()) {
//                queryWrapper.like("title", title);
//            }
//
//            if (author != null && !author.trim().isEmpty()) {
//                queryWrapper.like("author", author);
//            }
//
//            if (status != null) {
//                queryWrapper.eq("status", status);
//            }
//
//            queryWrapper.orderByDesc("created_at");
//            IPage<Posts> postsPage = postsService.page(pageParam, queryWrapper);
//
//            log.info("【Admin】获取帖子列表成功 - 页码:{}, 数量:{}", page, postsPage.getRecords().size());
//            return Result.success(postsPage);
//
//        } catch (Exception e) {
//            log.error("【Admin】获取帖子列表异常", e);
//            return Result.error("获取帖子列表失败");
//        }
//    }
//
//    /**
//     * ✅ 获取评论列表（分页 + 条件查询）
//     */
//    @GetMapping("/comments")
//    public Result<IPage<Comments>> getCommentsList(
//            @RequestParam(defaultValue = "1") Integer page,
//            @RequestParam(defaultValue = "10") Integer size,
//            @RequestParam(required = false) String content,
//            @RequestParam(required = false) String username,
//            @RequestParam(required = false) Integer status) {
//
//        try {
//            Page<Comments> pageParam = new Page<>(page, size);
//            QueryWrapper<Comments> queryWrapper = new QueryWrapper<>();
//
//            if (content != null && !content.trim().isEmpty()) {
//                queryWrapper.like("content", content);
//            }
//
//            if (username != null && !username.trim().isEmpty()) {
//                queryWrapper.like("username", username);
//            }
//
//            if (status != null) {
//                queryWrapper.eq("status", status);
//            }
//
//            queryWrapper.orderByDesc("created_at");
//            IPage<Comments> commentsPage = commentsService.page(pageParam, queryWrapper);
//
//            log.info("【Admin】获取评论列表成功 - 页码:{}, 数量:{}", page, commentsPage.getRecords().size());
//            return Result.success(commentsPage);
//
//        } catch (Exception e) {
//            log.error("【Admin】获取评论列表异常", e);
//            return Result.error("获取评论列表失败");
//        }
//    }
//
//    /**
//     * ✅ 强制删除帖子（同时删除其下所有评论）
//     */
//    @DeleteMapping("/posts/{id}")
//    public Result<String> deletePost(@PathVariable Long id) {
//        try {
//            // 删除该帖子的所有评论
//            int deletedComments = commentsService.getBaseMapper().delete(
//                    new QueryWrapper<Comments>().eq("post_id", id)
//            );
//
//            // 删除帖子本身
//            boolean success = postsService.removeById(id);
//
//            if (success) {
//                log.info("【Admin】删除帖子成功，ID:{}，清理评论:{}条", id, deletedComments);
//                return Result.success("帖子及相关评论已全部删除");
//            } else {
//                return Result.success("帖子不存在或已被删除");
//            }
//        } catch (Exception e) {
//            log.error("【Admin】删除帖子异常，ID: {}", id, e);
//            return Result.error("删除失败");
//        }
//    }
//
//    /**
//     * ✅ 删除单条评论
//     */
//    @DeleteMapping("/comments/{id}")
//    public Result<String> deleteComment(@PathVariable Long id) {
//        try {
//            boolean success = commentsService.removeById(id);
//            if (success) {
//                log.info("【Admin】删除评论成功，ID: {}", id);
//                return Result.success("评论已删除");
//            } else {
//                return Result.success("评论不存在或已被删除");
//            }
//        } catch (Exception e) {
//            log.error("【Admin】删除评论异常，ID: {}", id, e);
//            return Result.error("删除失败");
//        }
//    }
//
//    /**
//     * ✅ 更新帖子状态（如封禁/恢复）
//     */
//    @PutMapping("/posts/{id}/status/{status}")
//    public Result<String> updatePostStatus(@PathVariable Long id, @PathVariable Integer status) {
//        try {
//            Posts post = postsService.getById(id);
//            if (post == null) return Result.fail("帖子不存在");
//
//            post.setStatus(status);
//            boolean success = postsService.updateById(post);
//
//            return success ? Result.success("状态更新成功") : Result.fail("状态更新失败");
//        } catch (Exception e) {
//            log.error("【Admin】更新帖子状态异常，ID: {}", id, e);
//            return Result.error("状态更新失败");
//        }
//    }
//
//    /**
//     * ✅ 更新评论状态（如审核通过/屏蔽）
//     */
//    @PutMapping("/comments/{id}/status/{status}")
//    public Result<String> updateCommentStatus(@PathVariable Long id, @PathVariable Integer status) {
//        try {
//            Comments comment = commentsService.getById(id);
//            if (comment == null) return Result.fail("评论不存在");
//
//            comment.setStatus(status);
//            boolean success = commentsService.updateById(comment);
//
//            return success ? Result.success("状态更新成功") : Result.fail("状态更新失败");
//        } catch (Exception e) {
//            log.error("【Admin】更新评论状态异常，ID: {}", id, e);
//            return Result.error("状态更新失败");
//        }
//    }
//
//    /**
//     * ✅ 获取社区统计信息
//     */
//    @GetMapping("/stats/overview")
//    public Result<Map<String, Object>> getCommunityStats() {
//        try {
//            Map<String, Object> stats = new HashMap<>();
//
//            stats.put("totalPosts", postsService.count());
//            stats.put("totalComments", commentsService.count());
//            stats.put("activePosts", postsService.count(new QueryWrapper<Posts>().eq("status", 1)));
//            stats.put("activeComments", commentsService.count(new QueryWrapper<Comments>().eq("status", 1)));
//
//            log.info("【Admin】获取社区统计成功: {}", stats);
//            return Result.success(stats);
//
//        } catch (Exception e) {
//            log.error("【Admin】获取社区统计异常", e);
//            return Result.error("获取统计失败");
//        }
//    }
//}
