package com.xslx.diet_exercise.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xslx.diet_exercise.domain.Comments;
import com.xslx.diet_exercise.domain.Likes;
import com.xslx.diet_exercise.domain.Posts;
import com.xslx.diet_exercise.mapper.CommentsMapper;
import com.xslx.diet_exercise.mapper.LikesMapper;
import com.xslx.diet_exercise.mapper.PostsMapper;
import com.xslx.diet_exercise.service.CommentsService;
import com.xslx.diet_exercise.service.LikesService;
import com.xslx.diet_exercise.service.PostsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Slf4j
@Service
public class PostsServiceImpl extends ServiceImpl<PostsMapper, Posts> implements PostsService {

    @Value("${file.upload-dir:uploads/}")
    private String uploadDir;

    @Value("${server.port:8080}")
    private String serverPort;
    @Autowired
    private CommentsService commentsService;

    @Autowired
    private LikesService likesService;
    @Override
    @Transactional
    public Posts createPost(Posts post, MultipartFile[] images) {
        try {
            // 处理图片上传
            if (images != null && images.length > 0) {
                List<String> imageUrls = new ArrayList<>();
                for (MultipartFile image : images) {
                    if (!image.isEmpty()) {
                        String imageUrl = uploadImage(image);
                        if (imageUrl != null && !imageUrl.trim().isEmpty()) {
                            imageUrls.add(imageUrl);
                            log.info("图片上传成功: {}", imageUrl);
                        }
                    }
                }
                // 将图片URL列表转换为逗号分隔的字符串
                if (!imageUrls.isEmpty()) {
                    String imagesString = String.join(",", imageUrls);
                    post.setImages(imagesString);
                    log.info("设置帖子图片字段: {}", imagesString);
                } else {
                    log.info("没有有效的图片被上传");
                    post.setImages(null); // 确保没有图片时设置为null
                }
            } else {
                log.info("没有接收到图片文件");
                post.setImages(null); // 确保没有图片时设置为null
            }

            post.setCreatedAt(new Date());
            post.setUpdatedAt(new Date());
            post.setLikesCount(0);
            post.setCommentsCount(0);
            post.setViewsCount(0);
            post.setStatus(1);

            save(post);
            log.info("帖子创建成功，ID: {}, 标题: {}, 图片字段内容: {}",
                    post.getId(), post.getTitle(), post.getImages());
            return post;
        } catch (Exception e) {
            log.error("创建帖子失败", e);
            throw new RuntimeException("创建帖子失败: " + e.getMessage());
        }
    }

    // 在 PostsServiceImpl 中添加调试信息
    @Override
    public String uploadImage(MultipartFile file) {
        try {
            // 创建上传目录
            File dir = new File(uploadDir);
            if (!dir.exists()) {
                boolean created = dir.mkdirs();
                log.info("创建上传目录: {}, 成功: {}", dir.getAbsolutePath(), created);
            }

            log.info("上传目录绝对路径: {}", dir.getAbsolutePath());
            log.info("上传目录是否存在: {}", dir.exists());
            log.info("上传目录可写: {}", dir.canWrite());

            // 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String fileName = UUID.randomUUID().toString() + fileExtension;

            // 保存文件
            File dest = new File(uploadDir + fileName);
            file.transferTo(dest);

            // 检查文件是否真的保存成功
            log.info("文件保存路径: {}", dest.getAbsolutePath());
            log.info("文件是否存在: {}", dest.exists());
            log.info("文件大小: {} bytes", dest.length());

            // 返回完整的访问URL
            String imageUrl = "/uploads/" + fileName;
            log.info("图片访问URL: {}", imageUrl);
            return imageUrl;
        } catch (IOException e) {
            log.error("图片上传失败", e);
            return null;
        }
    }
    @Override
    public List<Posts> getPostsList(Integer page, Integer size, String category) {
        Page<Posts> pageParam = new Page<>(page, size);
        QueryWrapper<Posts> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 1);
        queryWrapper.orderByDesc("created_at");

        if (category != null && !category.isEmpty()) {
            queryWrapper.eq("category", category);
        }

        return baseMapper.selectPage(pageParam, queryWrapper).getRecords();
    }

    @Override
    public Posts getPostDetail(Long id) {
        Posts post = getById(id);
        if (post != null && post.getStatus() == 1) {
            // 增加浏览数
            post.setViewsCount(post.getViewsCount() + 1);
            updateById(post);
        }
        return post;
    }

    @Override
    public List<Posts> getUserPosts(Long userId) {
        QueryWrapper<Posts> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.eq("status", 1);
        queryWrapper.orderByDesc("created_at");
        return list(queryWrapper);
    }

    @Override
    public boolean deletePost(Long id, Long userId) {
        Posts post = getById(id);
        if (post != null && post.getUserId().equals(userId)) {
            post.setStatus(0);
            return updateById(post);
        }
        return false;
    }

    @Override
    public Posts updatePost(Posts post) {
        post.setUpdatedAt(new Date());
        updateById(post);
        return post;
    }
    @Override
    public Map<String, Object> getCommunityStats() {
        Map<String, Object> stats = new HashMap<>();

        try {
            // 使用事务确保数据一致性
            // 总帖子数（只统计正常状态的帖子）
            QueryWrapper<Posts> postWrapper = new QueryWrapper<>();
            postWrapper.eq("status", 1);
            long totalPosts = count(postWrapper);
            stats.put("totalPosts", (int) totalPosts);

            // 总评论数（只统计正常状态的评论）
            QueryWrapper<Comments> commentWrapper = new QueryWrapper<>();
            commentWrapper.eq("status", 1);
            long totalComments = commentsService.count(commentWrapper);
            stats.put("totalComments", (int) totalComments);

            // 总点赞数（统计所有点赞记录）
            QueryWrapper<Likes> likesWrapper = new QueryWrapper<>();
            long totalLikes = likesService.count(likesWrapper);
            stats.put("totalLikes", (int) totalLikes);

            // 计算互动率
            double engagementRate = 0;
            if (totalPosts > 0) {
                engagementRate = (double) (totalLikes + totalComments) / totalPosts * 100;
            }
            stats.put("engagementRate", String.format("%.1f%%", engagementRate));

            log.info("社区统计计算完成 - 帖子: {}, 评论: {}, 点赞: {}, 互动率: {}",
                    totalPosts, totalComments, totalLikes, engagementRate);

        } catch (Exception e) {
            log.error("计算社区统计时发生错误", e);
            // 设置安全的默认值
            stats.put("totalPosts", 0);
            stats.put("totalComments", 0);
            stats.put("totalLikes", 0);
            stats.put("engagementRate", "0%");
        }

        return stats;
    }

    @Override
    public Page<Posts> getAdminPostsList(Page<Posts> page, QueryWrapper<Posts> queryWrapper) {
        return baseMapper.selectPage(page, queryWrapper);
}
}