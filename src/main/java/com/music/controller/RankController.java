package com.music.controller;

import com.music.request.RankRequest;
import com.music.result.Result;
import com.music.service.RankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/*
评分/排行
 */
@RestController
@RequestMapping("/rank")
public class RankController {

    @Autowired
    private RankService service;

    /**
     * 添加排行榜
     * @param rankRequest
     * @return
     */
    @PostMapping("/addRank")
    public Result addRank(@RequestBody RankRequest rankRequest){
        return service.addRank(rankRequest);
    }

    /**
     * 删除排行榜
     * @param id
     * @return
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteRank(@PathVariable Integer id){
        return service.deleteRank(id);
    }

    /**
     * 更新排行榜信息
     * @param id
     * @param rankRequest
     * @return
     */
    @PutMapping("/update/{id}")
    public Result updateRank(@PathVariable Integer id, @RequestBody RankRequest rankRequest){
        return service.updateRank(id, rankRequest);
    }

    /**
     * 查询所有排行榜
     * @return
     */
    @GetMapping("/getAllRanks")
    public Result getAllRanks(){
        return service.getAllRanks();
    }

    /**
     * 根据ID查询排行榜
     * @param id
     * @return
     */
    @GetMapping("/getRankById/{id}")
    public Result getRankById(@PathVariable Integer id){
        return service.getRankById(id);
    }

    /**
     * 根据名称搜索排行榜
     * @param name
     * @return
     */
    @GetMapping("/searchRanksByName")
    public Result searchRanksByName(@RequestParam String name){
        return service.searchRanksByName(name);
    }
}