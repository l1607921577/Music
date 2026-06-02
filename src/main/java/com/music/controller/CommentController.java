package com.music.controller;

import com.music.request.CommentRequest;
import com.music.result.Result;
import com.music.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/*
评论
 */
@RestController
@RequestMapping("/comment")
public class CommentController {

    @Autowired
    private CommentService service;

    /**
     * 发表评论
     */
    @PostMapping("/addComment")
    public Result addComment(@RequestBody CommentRequest commentRequest){
        return service.addComment(commentRequest);
    }

    /**
     * 删除评论(根据评论id)
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteComment(@PathVariable Integer id){
        return service.deleteComment(id);
    }

    /**
     * 根据歌曲ID查询评论列表
     */
    @GetMapping("/getBySongId/{songId}")
    public Result getCommentsBySongId(@PathVariable Integer songId){
        return service.getCommentsBySongId(songId);
    }

    /**
     * 根据用户ID查询评论列表
     */
    @GetMapping("/getByUserId/{userId}")
    public Result getCommentsByUserId(@PathVariable Integer userId){
        return service.getCommentsByUserId(userId);
    }

    /**
     * 更新评论内容
     */
    @PutMapping("/update/{id}")
    public Result updateComment(@PathVariable Integer id, @RequestParam String content){
        return service.updateComment(id, content);
    }
}