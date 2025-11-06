//// LikesServiceImpl.java
//package com.xslx.diet_exercise.service.impl;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//import com.xslx.diet_exercise.domain.Comments;
//import com.xslx.diet_exercise.domain.Likes;
//import com.xslx.diet_exercise.domain.Posts;
//import com.xslx.diet_exercise.mapper.LikesMapper;
//import com.xslx.diet_exercise.service.CommentsService;
//import com.xslx.diet_exercise.service.LikesService;
//import com.xslx.diet_exercise.service.PostsService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDateTime;
//import java.util.HashMap;
//import java.util.Map;
//
//@Slf4j
//@Service
//public class LikesServiceImpl extends ServiceImpl<LikesMapper, Likes> implements LikesService {
//
//    @Autowired
//    private PostsService postsService;
//
//    @Autowired
//    private CommentsService commentsService;
//
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public Map<String, Object> toggleLike(Likes like) {
//        Map<String, Object> result = new HashMap<>();
//
//        QueryWrapper<Likes> wrapper = new QueryWrapper<>();
//        wrapper.eq("user_id", like.getUserId())
//                .eq("post_id", like.getPostId())
//                .eq("comment_id", like.getCommentId());
//
//        Likes existing = this.getOne(wrapper);
//
//        if (existing != null) {
//            // 取消点赞
//            this.removeById(existing.getId());
//            updateLikeCount(like, -1);
//            result.put("message", "已取消点赞");
//            result.put("action", "unlike");
//            log.info("用户取消点赞，用户ID: {}, 目标ID: {}", like.getUserId(),
//                    like.getPostId() != null ? like.getPostId() : like.getCommentId());
//        } else {
//            // 点赞
//            like.setCreatedAt(LocalDateTime.now());
//            this.save(like);
//            updateLikeCount(like, 1);
//            result.put("message", "点赞成功");
//            result.put("action", "like");
//            log.info("用户点赞成功，用户ID: {}, 目标ID: {}", like.getUserId(),
//                    like.getPostId() != null ? like.getPostId() : like.getCommentId());
//        }
//
//        return result;
//    }
//
//    @Override
//    public boolean checkUserLike(Long userId, Long postId, Long commentId) {
//        QueryWrapper<Likes> wrapper = new QueryWrapper<>();
//        wrapper.eq("user_id", userId)
//                .eq("post_id", postId)
//                .eq("comment_id", commentId);
//        return this.getOne(wrapper) != null;
//    }
//
//    /**
//     * 更新点赞数量
//     */
//    private void updateLikeCount(Likes like, int change) {
//        try {
//            if (like.getPostId() != null) {
//                Posts post = postsService.getById(like.getPostId());
//                if (post != null) {
//                    int newCount = Math.max(0, post.getLikesCount() + change);
//                    post.setLikesCount(newCount);
//                    postsService.updateById(post);
//                }
//            } else if (like.getCommentId() != null) {
//                Comments comment = commentsService.getById(like.getCommentId());
//                if (comment != null) {
//                    int newCount = Math.max(0, comment.getLikesCount() + change);
//                    comment.setLikesCount(newCount);
//                    commentsService.updateById(comment);
//                }
//            }
//        } catch (Exception e) {
//            log.error("更新点赞数量失败", e);
//        }
//    }
//}