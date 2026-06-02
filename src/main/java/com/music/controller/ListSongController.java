package com.music.controller;

import com.music.request.ListSongRequest;
import com.music.result.Result;
import com.music.service.ListSongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 歌单歌曲关联控制器
 */
@RestController
@RequestMapping("/listSong")
public class ListSongController {

    @Autowired
    private ListSongService listSongService;

    /**
     * 添加歌曲到歌单
     */
    @PostMapping("/add")
    public Result add(@RequestBody ListSongRequest request) {
        return listSongService.addListSong(request);
    }

    /**
     * 批量添加歌曲到歌单
     */
    @PostMapping("/batchAdd/{songListId}")
    public Result batchAdd(@PathVariable Integer songListId, @RequestBody List<Integer> songIds) {
        return listSongService.batchAddListSong(songListId, songIds);
    }

    /**
     * 从歌单移除歌曲
     */
    @DeleteMapping("/delete/{songId}/{songListId}")
    public Result delete(@PathVariable Integer songId, @PathVariable Integer songListId) {
        return listSongService.deleteListSong(songId, songListId);
    }

    /**
     * 查询歌单下的所有歌曲
     */
    @GetMapping("/songs/{songListId}")
    public Result getSongsBySongListId(@PathVariable Integer songListId) {
        return listSongService.getSongsBySongListId(songListId);
    }

    /**
     * 查询歌曲所在的所有歌单ID
     */
    @GetMapping("/songLists/{songId}")
    public Result getSongListIdsBySongId(@PathVariable Integer songId) {
        return listSongService.getSongListIdsBySongId(songId);
    }
}