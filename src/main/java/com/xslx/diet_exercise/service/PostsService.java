package com.xslx.diet_exercise.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xslx.diet_exercise.domain.Likes;
import com.xslx.diet_exercise.domain.Posts;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface PostsService extends IService<Posts> {
    Posts createPost(Posts post, MultipartFile[] images);
    List<Posts> getPostsList(Integer page, Integer size, String category);
    Posts getPostDetail(Long id);
    List<Posts> getUserPosts(Long userId);
    boolean deletePost(Long id, Long userId);
    Posts updatePost(Posts post);
    String uploadImage(MultipartFile file);
    /**
     * 获取社区统计
     */
    Map<String, Object> getCommunityStats();
    Page<Posts> getAdminPostsList(Page<Posts> page, QueryWrapper<Posts> queryWrapper);
}