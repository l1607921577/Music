package com.music.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.music.entity.Rank;
import com.music.request.RankRequest;
import com.music.result.Result;

public interface RankService extends IService<Rank> {

    /**
     * 添加评分/排行
     * @param rankRequest
     * @return
     */
    Result addRank(RankRequest rankRequest);

    /**
     * 删除评分/排行
     * @param id
     * @return
     */
    Result deleteRank(Integer id);

    /**
     * 更新评分/排行信息
     * @param id
     * @param rankRequest
     * @return
     */
    Result updateRank(Integer id, RankRequest rankRequest);

    /**
     * 查询所有评分/排行
     * @return
     */
    Result getAllRanks();

    /**
     * 根据ID查询评分/排行
     * @param id
     * @return
     */
    Result getRankById(Integer id);

    /**
     * 根据名称搜索评分/排行
     * @param name
     * @return
     */
    Result searchRanksByName(String name);
}
