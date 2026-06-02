package com.music.controller;

import com.music.result.Result;
import com.music.service.SingerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


/*
歌手
 */
@RestController
@RequestMapping("/singer")
public class SingerController {
    @Autowired
    private SingerService singerService;

    /**
     * 根据id 删除歌手
     * @param id
     */

    @DeleteMapping("/deleteSinger/{id}")
    public Result deleteSinger(@PathVariable Integer id){
        return singerService.deleteSinger(id);
    }

    /**
     * 根据id 查询单个歌手
     * @param id
     */
    @GetMapping("/selectSinger/{id}")
    public Result selectSinger(@PathVariable Integer id){
        return singerService.selectSinger(id);
    }
}
