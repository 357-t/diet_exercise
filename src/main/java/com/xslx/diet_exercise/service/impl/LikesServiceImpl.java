package com.xslx.diet_exercise.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xslx.diet_exercise.domain.Likes;
import com.xslx.diet_exercise.domain.Posts;
import com.xslx.diet_exercise.domain.Comments;
import com.xslx.diet_exercise.mapper.LikesMapper;
import com.xslx.diet_exercise.mapper.PostsMapper;
import com.xslx.diet_exercise.mapper.CommentsMapper;
import com.xslx.diet_exercise.service.LikesService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class LikesServiceImpl extends ServiceImpl<LikesMapper, Likes> implements LikesService {

    @Autowired
    private LikesMapper likesMapper;

    @Autowired
    private PostsMapper postsMapper;

    @Autowired
    private CommentsMapper commentsMapper;

    @Override
    @Transactional
    public Map<String, Object> toggleLike(Long userId, Long postId, Long commentId) {
        Map<String, Object> result = new HashMap<>();

        // 检查是否已经点赞
        QueryWrapper<Likes> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);

        if (postId != null) {
            queryWrapper.eq("post_id", postId);
        }
        if (commentId != null) {
            queryWrapper.eq("comment_id", commentId);
        }

        Likes existingLike = getOne(queryWrapper);

        if (existingLike != null) {
            // 取消点赞
            removeById(existingLike.getId());
            result.put("liked", false);
            log.info("用户取消点赞，用户ID: {}, 帖子ID: {}, 评论ID: {}", userId, postId, commentId);
        } else {
            // 点赞
            Likes like = new Likes();
            like.setUserId(userId);
            like.setPostId(postId);
            like.setCommentId(commentId);
            like.setCreatedAt(new Date());

            save(like);
            result.put("liked", true);
            log.info("用户点赞成功，用户ID: {}, 帖子ID: {}, 评论ID: {}", userId, postId, commentId);
        }

        // 更新点赞数量
        int likesCount = updateLikesCount(postId, commentId);
        result.put("likesCount", likesCount);

        return result;
    }

    @Override
    public boolean checkLike(Long userId, Long postId, Long commentId) {
        QueryWrapper<Likes> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);

        if (postId != null) {
            queryWrapper.eq("post_id", postId);
        }
        if (commentId != null) {
            queryWrapper.eq("comment_id", commentId);
        }

        // 修复：使用 long 类型的 count() 方法，然后比较
        long count = count(queryWrapper);
        return count > 0;
    }

    @Override
    public int getLikeCount(Long postId, Long commentId) {
        QueryWrapper<Likes> queryWrapper = new QueryWrapper<>();

        if (postId != null) {
            queryWrapper.eq("post_id", postId);
        }
        if (commentId != null) {
            queryWrapper.eq("comment_id", commentId);
        }

        // 修复：将 long 转换为 int
        long count = count(queryWrapper);
        return (int) count; // 或者使用 Math.toIntExact(count) 如果担心溢出
    }

    @Override
    public List<Likes> getUserLikes(Long userId) {
        QueryWrapper<Likes> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.orderByDesc("created_at");

        return list(queryWrapper);
    }

    /**
     * 更新帖子或评论的点赞数量
     */
    private int updateLikesCount(Long postId, Long commentId) {
        int likesCount = getLikeCount(postId, commentId);

        if (postId != null) {
            // 更新帖子的点赞数
            Posts post = postsMapper.selectById(postId);
            if (post != null) {
                post.setLikesCount(likesCount);
                postsMapper.updateById(post);
            }
        } else if (commentId != null) {
            // 更新评论的点赞数
            Comments comment = commentsMapper.selectById(commentId);
            if (comment != null) {
                comment.setLikesCount(likesCount);
                commentsMapper.updateById(comment);
            }
        }

        return likesCount;
    }
    @Override
    public long count(QueryWrapper<Likes> wrapper) {
        return baseMapper.selectCount(wrapper);
    }
}