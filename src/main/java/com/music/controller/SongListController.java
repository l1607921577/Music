package com.music.controller;

/*
歌单
 */

import com.music.entity.SongList;
import com.music.result.Result;
import com.music.service.SongListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/songlist")
public class SongListController {
    @Autowired
    private SongListService songListService;


    // 查询所有1
    @GetMapping("/list")
    public Result<List<SongList>> list() {
        return songListService.listAll();
    }

    // 根据id查询
    @GetMapping("/{id}")
    public Result<SongList> get(@PathVariable Long id) {
        return songListService.getById(id);
    }

    // 新增歌单（必须传name）
    @PostMapping("/add")
    public Result<Void> add(@RequestBody SongList songList) {
        return songListService.add(songList);
    }

    // 修改：名称、简介、图片
    @PostMapping("/update")
    public Result<Void> update(@RequestBody SongList songList) {
        return songListService.updateInfo(songList);
    }

    // 删除
    @GetMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        return songListService.deleteById(id);
    }
}
