// CommunityServiceImpl.java
package com.xslx.diet_exercise.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xslx.diet_exercise.domain.Comments;
import com.xslx.diet_exercise.domain.Likes;
import com.xslx.diet_exercise.domain.Posts;
import com.xslx.diet_exercise.mapper.CommentsMapper;
import com.xslx.diet_exercise.mapper.LikesMapper;
import com.xslx.diet_exercise.mapper.PostsMapper;
import com.xslx.diet_exercise.service.CommunityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class CommunityServiceImpl implements CommunityService {

    @Autowired
    private PostsMapper postsMapper;

    @Autowired
    private CommentsMapper commentsMapper;

    @Autowired
    private LikesMapper likesMapper;

    // ==================== 帖子相关方法 ====================

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Posts createPost(Posts posts) {
        posts.setCreatedAt(LocalDateTime.now());
        posts.setUpdatedAt(LocalDateTime.now());
        posts.setLikesCount(0);
        posts.setCommentsCount(0);
        posts.setViewsCount(0);
        posts.setStatus(1); // 默认正常状态

        postsMapper.insert(posts);
        log.info("帖子发布成功，ID: {}, 标题: {}", posts.getId(), posts.getTitle());
        return posts;
    }

    @Override
    public List<Posts> getPostsList() {
        return postsMapper.selectList(new QueryWrapper<Posts>()
                .eq("status", 1)
                .orderByDesc("created_at"));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Posts getPostDetail(Long id) {
        Posts post = postsMapper.selectById(id);
        if (post != null) {
            // 增加浏览量
            post.setViewsCount(post.getViewsCount() + 1);
            postsMapper.updateById(post);
            log.info("帖子浏览数更新，ID: {}, 当前浏览数: {}", id, post.getViewsCount());
        }
        return post;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deletePost(Long id) {
        try {
            // 删除该帖子的所有评论
            int deletedComments = commentsMapper.delete(
                    new QueryWrapper<Comments>().eq("post_id", id)
            );

            // 删除该帖子的所有点赞
            int deletedLikes = likesMapper.delete(
                    new QueryWrapper<Likes>().eq("post_id", id)
            );

            // 删除帖子本身
            int result = postsMapper.deleteById(id);

            log.info("删除帖子成功，ID: {}, 清理评论: {}条, 清理点赞: {}条",
                    id, deletedComments, deletedLikes);
            return result > 0;
        } catch (Exception e) {
            log.error("删除帖子失败，ID: {}", id, e);
            return false;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updatePostStatus(Long id, Integer status) {
        Posts post = postsMapper.selectById(id);
        if (post == null) {
            log.warn("更新帖子状态失败，帖子不存在，ID: {}", id);
            return false;
        }

        post.setStatus(status);
        post.setUpdatedAt(LocalDateTime.now());
        int result = postsMapper.updateById(post);

        if (result > 0) {
            log.info("更新帖子状态成功，ID: {}, 状态: {}", id, status);
            return true;
        }
        return false;
    }

    @Override
    public IPage<Posts> getPostsPage(Integer page, Integer size, String title, String author, Integer status) {
        Page<Posts> pageParam = new Page<>(page, size);
        QueryWrapper<Posts> queryWrapper = new QueryWrapper<>();

        if (title != null && !title.trim().isEmpty()) {
            queryWrapper.like("title", title);
        }

        if (author != null && !author.trim().isEmpty()) {
            queryWrapper.like("author", author);
        }

        if (status != null) {
            queryWrapper.eq("status", status);
        }

        queryWrapper.orderByDesc("created_at");
        return postsMapper.selectPage(pageParam, queryWrapper);
    }

    // ==================== 评论相关方法 ====================

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Comments createComment(Comments comments) {
        comments.setCreatedAt(LocalDateTime.now());
        comments.setUpdatedAt(LocalDateTime.now());
        comments.setLikesCount(0);
        comments.setStatus(1); // 默认正常状态

        commentsMapper.insert(comments);

        // 更新帖子的评论数
        Posts post = postsMapper.selectById(comments.getPostId());
        if (post != null) {
            post.setCommentsCount(post.getCommentsCount() + 1);
            post.setUpdatedAt(LocalDateTime.now());
            postsMapper.updateById(post);
            log.info("评论发布成功，帖子ID: {}, 评论ID: {}, 当前评论数: {}",
                    comments.getPostId(), comments.getId(), post.getCommentsCount());
        }

        return comments;
    }

    @Override
    public List<Comments> getCommentsByPostId(Long postId) {
        return commentsMapper.selectList(new QueryWrapper<Comments>()
                .eq("post_id", postId)
                .eq("status", 1)
                .orderByAsc("created_at"));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteComment(Long id) {
        Comments comment = commentsMapper.selectById(id);
        if (comment == null) {
            return true; // 如果评论不存在，认为删除成功
        }

        int result = commentsMapper.deleteById(id);
        if (result > 0) {
            // 更新帖子的评论数
            Posts post = postsMapper.selectById(comment.getPostId());
            if (post != null && post.getCommentsCount() > 0) {
                post.setCommentsCount(post.getCommentsCount() - 1);
                post.setUpdatedAt(LocalDateTime.now());
                postsMapper.updateById(post);
            }

            // 删除该评论的所有点赞
            likesMapper.delete(new QueryWrapper<Likes>().eq("comment_id", id));

            log.info("删除评论成功，ID: {}", id);
            return true;
        }
        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateCommentStatus(Long id, Integer status) {
        Comments comment = commentsMapper.selectById(id);
        if (comment == null) {
            log.warn("更新评论状态失败，评论不存在，ID: {}", id);
            return false;
        }

        comment.setStatus(status);
        comment.setUpdatedAt(LocalDateTime.now());
        int result = commentsMapper.updateById(comment);

        if (result > 0) {
            log.info("更新评论状态成功，ID: {}, 状态: {}", id, status);
            return true;
        }
        return false;
    }

    @Override
    public IPage<Comments> getCommentsPage(Integer page, Integer size, String content, String username, Integer status) {
        Page<Comments> pageParam = new Page<>(page, size);
        QueryWrapper<Comments> queryWrapper = new QueryWrapper<>();

        if (content != null && !content.trim().isEmpty()) {
            queryWrapper.like("content", content);
        }

        if (username != null && !username.trim().isEmpty()) {
            queryWrapper.like("user_name", username);
        }

        if (status != null) {
            queryWrapper.eq("status", status);
        }

        queryWrapper.orderByDesc("created_at");
        return commentsMapper.selectPage(pageParam, queryWrapper);
    }

    // ==================== 点赞相关方法 ====================

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> toggleLike(Likes like) {
        Map<String, Object> result = new HashMap<>();

        QueryWrapper<Likes> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", like.getUserId())
                .eq("post_id", like.getPostId())
                .eq("comment_id", like.getCommentId());

        Likes existing = likesMapper.selectOne(wrapper);

        if (existing != null) {
            // 取消点赞
            likesMapper.deleteById(existing.getId());
            updateLikeCount(like, -1);
            result.put("message", "已取消点赞");
            result.put("action", "unlike");
            log.info("用户取消点赞，用户ID: {}, 目标ID: {}", like.getUserId(),
                    like.getPostId() != null ? like.getPostId() : like.getCommentId());
        } else {
            // 点赞
            like.setCreatedAt(LocalDateTime.now());
            likesMapper.insert(like);
            updateLikeCount(like, 1);
            result.put("message", "点赞成功");
            result.put("action", "like");
            log.info("用户点赞成功，用户ID: {}, 目标ID: {}", like.getUserId(),
                    like.getPostId() != null ? like.getPostId() : like.getCommentId());
        }

        return result;
    }

    @Override
    public boolean checkUserLike(Long userId, Long postId, Long commentId) {
        QueryWrapper<Likes> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId)
                .eq("post_id", postId)
                .eq("comment_id", commentId);
        return likesMapper.selectOne(wrapper) != null;
    }

    /**
     * 更新点赞数量
     */
    private void updateLikeCount(Likes like, int change) {
        try {
            if (like.getPostId() != null && like.getPostId() != 0) {
                Posts post = postsMapper.selectById(like.getPostId());
                if (post != null) {
                    int newCount = Math.max(0, post.getLikesCount() + change);
                    post.setLikesCount(newCount);
                    post.setUpdatedAt(LocalDateTime.now());
                    postsMapper.updateById(post);
                }
            } else if (like.getCommentId() != null && like.getCommentId() != 0) {
                Comments comment = commentsMapper.selectById(like.getCommentId());
                if (comment != null) {
                    int newCount = Math.max(0, comment.getLikesCount() + change);
                    comment.setLikesCount(newCount);
                    comment.setUpdatedAt(LocalDateTime.now());
                    commentsMapper.updateById(comment);
                }
            }
        } catch (Exception e) {
            log.error("更新点赞数量失败", e);
        }
    }

    // ==================== 统计相关方法 ====================

    @Override
    public Map<String, Object> getCommunityStats() {
        Map<String, Object> stats = new HashMap<>();

        stats.put("totalPosts", postsMapper.selectCount(null));
        stats.put("totalComments", commentsMapper.selectCount(null));
        stats.put("activePosts", postsMapper.selectCount(new QueryWrapper<Posts>().eq("status", 1)));
        stats.put("activeComments", commentsMapper.selectCount(new QueryWrapper<Comments>().eq("status", 1)));
        stats.put("totalLikes", likesMapper.selectCount(null));

        log.info("获取社区统计成功: {}", stats);
        return stats;
    }
}