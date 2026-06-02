package com.music.controller;

import com.music.entity.Collect;
import com.music.request.CollectRequest;
import com.music.result.Result;
import com.music.service.CollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/*
收藏
 */
@RestController
@RequestMapping("/collect")
public class CollectController {
    @Autowired
    private CollectService collectService;

    /**
     * 添加收藏
     */
    @PostMapping("/add")
    public Result addCollect(@RequestBody CollectRequest collect) {
        return collectService.addCollect(collect);
    }

    /**
     * 删除收藏
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteCollect(@PathVariable Integer id) {
        return collectService.deleteCollect(id);
    }

    /**
     * 查询所有收藏
     */
    @GetMapping("/all")
    public Result allCollect() {
        return collectService.getCollectList();
    }

    /**
     * 根据用户ID查询收藏列表
     */
    @GetMapping("/byUser/{userId}")
    public Result getCollectByUser(@PathVariable Integer userId) {
        return collectService.getCollectByUser(userId);
    }

    /**
     * 根据歌曲ID查询收藏列表
     */
    @GetMapping("/bySong/{songId}")
    public Result getCollectBySong(@PathVariable Integer songId) {
        return collectService.getCollectBySong(songId);
    }

    /**
     * 检查用户是否已收藏某首歌曲
     */
    @GetMapping("/checkSongCollect/{userId}/{songId}")
    public Result checkSongCollect(@PathVariable Integer userId,
                                   @PathVariable Integer songId) {
        return collectService.checkSongCollect(userId, songId);
    }

    /**
     * 检查用户是否已收藏某个歌单
     */
    @GetMapping("/checkSongListCollect/{userId}/{songListId}")
    public Result checkSongListCollect(@PathVariable Integer userId,
                                       @PathVariable Integer songListId) {
        return collectService.checkSongListCollect(userId, songListId);
    }
}

