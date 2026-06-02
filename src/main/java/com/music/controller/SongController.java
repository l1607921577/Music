package com.music.controller;

import com.music.request.SongRequest;
import com.music.result.Result;
import com.music.service.SongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

/*
歌曲(指某一首)
 */
@RestController
@RequestMapping("/song")
@CrossOrigin(origins = "*")
public class SongController {

    @Autowired
    private SongService service;


    /**
     * 上传歌手信息和歌曲信息
     * @param songRequest
     * @return
     */
    @PostMapping("/uploadSong")
    public Result uploadSong(@RequestBody SongRequest songRequest){
        return service.uploadSong(songRequest);
    }

    /**
     * 删除歌曲信息
     * @return
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteSong(@PathVariable Integer id){
        return service.deleteSong(id);
    }

    /**
     * 更新歌曲和歌手信息
     * @param songRequest
     * @return
     */
    @PutMapping("/updateSong")
    public Result updateSong(@RequestBody SongRequest songRequest){
        return service.updateSong(songRequest);
    }

    /**
     * 查询单首歌曲
     * @param id
     * @return
     */
    @GetMapping("/getSongId/{id}")
    public Result getSongById(@PathVariable Integer id){
        return service.getSongById(id);
    }
    @GetMapping("/list")
    public Result getSongList(
            @RequestParam(defaultValue = "1")Integer current,
            @RequestParam(defaultValue = "10")Integer size){
        return service.getSongList(current, size);
    }




}
