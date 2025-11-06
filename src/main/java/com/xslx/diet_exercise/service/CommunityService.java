// CommunityService.java
package com.xslx.diet_exercise.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xslx.diet_exercise.domain.Comments;
import com.xslx.diet_exercise.domain.Likes;
import com.xslx.diet_exercise.domain.Posts;

import java.util.List;
import java.util.Map;

public interface CommunityService {
    
    // 帖子相关方法
    Posts createPost(Posts posts);
    List<Posts> getPostsList();
    Posts getPostDetail(Long id);
    boolean deletePost(Long id);
    boolean updatePostStatus(Long id, Integer status);
    IPage<Posts> getPostsPage(Integer page, Integer size, String title, String author, Integer status);
    
    // 评论相关方法
    Comments createComment(Comments comments);
    List<Comments> getCommentsByPostId(Long postId);
    boolean deleteComment(Long id);
    boolean updateCommentStatus(Long id, Integer status);
    IPage<Comments> getCommentsPage(Integer page, Integer size, String content, String username, Integer status);
    
    // 点赞相关方法
    Map<String, Object> toggleLike(Likes like);
    boolean checkUserLike(Long userId, Long postId, Long commentId);
    
    // 统计相关方法
    Map<String, Object> getCommunityStats();
}