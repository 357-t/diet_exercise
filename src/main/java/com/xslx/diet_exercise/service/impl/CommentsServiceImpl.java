package com.xslx.diet_exercise.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xslx.diet_exercise.domain.Comments;
import com.xslx.diet_exercise.mapper.CommentsMapper;
import com.xslx.diet_exercise.service.CommentsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class CommentsServiceImpl extends ServiceImpl<CommentsMapper, Comments> implements CommentsService {

    @Autowired
    private CommentsMapper commentsMapper;

    @Override
    @Transactional
    public Comments createComment(Comments comment) {
        // 设置创建时间和更新时间
        comment.setCreatedAt(new Date());
        comment.setUpdatedAt(new Date());
        comment.setLikesCount(0);
        comment.setStatus(1); // 1表示正常状态
        
        // 保存评论
        save(comment);
        
        log.info("评论创建成功，ID: {}, 帖子ID: {}", comment.getId(), comment.getPostId());
        return comment;
    }

    @Override
    public List<Comments> getPostComments(Long postId) {
        QueryWrapper<Comments> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("post_id", postId);
        queryWrapper.eq("status", 1); // 只查询正常状态的评论
        queryWrapper.orderByAsc("created_at"); // 按创建时间升序排列
        
        return list(queryWrapper);
    }

    @Override
    @Transactional
    public boolean deleteComment(Long id, Long userId) {
        Comments comment = getById(id);
        
        // 检查评论是否存在且属于该用户
        if (comment == null) {
            log.warn("评论不存在，ID: {}", id);
            return false;
        }
        
        if (!comment.getUserId().equals(userId)) {
            log.warn("用户无权限删除评论，用户ID: {}, 评论用户ID: {}", userId, comment.getUserId());
            return false;
        }
        
        // 软删除：将状态设置为0
        comment.setStatus(0);
        return updateById(comment);
    }

    @Override
    public List<Comments> getUserComments(Long userId) {
        QueryWrapper<Comments> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.eq("status", 1);
        queryWrapper.orderByDesc("created_at");
        
        return list(queryWrapper);
    }
    @Override
    public Page<Comments> getAdminCommentsList(Page<Comments> page, QueryWrapper<Comments> queryWrapper) {
        return baseMapper.selectPage(page, queryWrapper);
    }
}