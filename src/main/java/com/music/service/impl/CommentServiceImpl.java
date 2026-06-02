package com.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.music.entity.Comment;
import com.music.entity.Consumer;
import com.music.entity.Song;
import com.music.mapper.CommentMapper;
import com.music.mapper.ConsumerMapper;
import com.music.mapper.SongMapper;
import com.music.request.CommentRequest;
import com.music.result.CommentResult;
import com.music.result.Result;
import com.music.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {

    @Autowired
    private CommentMapper commentMapper;
    @Autowired
    private ConsumerMapper consumerMapper;
    @Autowired
    private SongMapper songMapper;

    @Override
    public Result addComment(CommentRequest commentRequest) {
        // 参数校验
        if (commentRequest.getUserId() == null) {
            return Result.fail("用户ID不能为空");
        }
        if (commentRequest.getSongId() == null) {
            return Result.fail("歌曲ID不能为空");
        }
        if (commentRequest.getContent() == null || commentRequest.getContent().trim().isEmpty()) {
            return Result.fail("评论内容不能为空");
        }
        // ==========新增2条数据库存在性校验==========
        // 校验用户是否存在
        Consumer consumer = consumerMapper.selectById(commentRequest.getUserId());
        if(ObjectUtils.isEmpty(consumer)){
            return Result.fail("评论用户不存在，无法发表评论");
        }
        // 校验歌曲是否存在（重点解决你当前songId=8无数据仍可新增的问题）
        Song song = songMapper.selectById(commentRequest.getSongId());
        if(ObjectUtils.isEmpty(song)){
            return Result.fail("ID为"+commentRequest.getSongId()+"的歌曲不存在，无法发表评论");
        }

        // 创建评论实体
        Comment comment = new Comment();
        comment.setUserId(commentRequest.getUserId());
        comment.setSongId(commentRequest.getSongId());
        comment.setContent(commentRequest.getContent());

        // 保存评论
        int saved = commentMapper.insert( comment);
        if (saved > 0) {
            return Result.success(comment);
        } else {
            return Result.fail("发表评论失败");
        }
    }

    @Override
    public Result deleteComment(Integer id) {
        if (id == null) {
            return Result.fail("评论ID不能为空");
        }

        // 检查评论是否存在
        Comment comment = commentMapper.selectById(id);
        if (comment == null) {
            return Result.fail("评论不存在");
        }

        // 删除评论
        int deleted = commentMapper.deleteById(id);
        if (deleted > 0) {
            return Result.success();
        } else {
            return Result.fail("删除评论失败");
        }
    }

    @Override
    public Result getCommentsBySongId(Integer songId) {
        if (songId == null) {
            return Result.fail("歌曲ID不能为空");
        }

        // 查询该歌曲的所有评论，按时间倒序
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getSongId, songId)
                .orderByDesc(Comment::getCreateTime);

        List<Comment> comments = commentMapper.selectList(wrapper);
        return Result.success(comments);
    }

    @Override
    public Result getCommentsByUserId(Integer userId) {
        if (userId == null) {
            return Result.fail("用户ID不能为空");
        }

        // 查询该用户的所有评论，按时间倒序
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getUserId, userId)
                .orderByDesc(Comment::getCreateTime);

        List<Comment> comments = commentMapper.selectList(wrapper);
        return Result.success(comments);
    }

    @Override
    public Result updateComment(Integer id, String content) {
        if (id == null) {
            return Result.fail("评论ID不能为空");
        }
        if (content == null || content.trim().isEmpty()) {
            return Result.fail("评论内容不能为空");
        }

        // 检查评论是否存在
        Comment comment = commentMapper.selectById(id);
        if (comment == null) {
            return Result.fail("评论不存在");
        }

        // 更新评论内容
        comment.setContent(content);
        int updated = commentMapper.updateById(comment);

        if (updated > 0) {
            return Result.success(comment);
        } else {
            return Result.fail("更新评论失败");
        }
    }
}