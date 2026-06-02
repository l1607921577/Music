package com.music.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.music.entity.Comment;
import com.music.request.CommentRequest;
import com.music.result.Result;

public interface CommentService extends IService<Comment> {

    /**
     * 发表评论
     * @param commentRequest
     * @return
     */
    Result addComment(CommentRequest commentRequest);

    /**
     * 删除评论
     * @param id
     * @return
     */
    Result deleteComment(Integer id);

    /**
     * 查询歌曲的所有评论
     * @param songId
     * @return
     */
    Result getCommentsBySongId(Integer songId);

    /**
     * 查询用户的所有评论
     * @param userId
     * @return
     */
    Result getCommentsByUserId(Integer userId);

    /**
     * 更新评论内容
     * @param id
     * @param content
     * @return
     */
    Result updateComment(Integer id, String content);
}