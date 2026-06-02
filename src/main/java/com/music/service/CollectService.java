package com.music.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.music.entity.Collect;
import com.music.entity.Rank;
import com.music.request.CollectRequest;
import com.music.result.Result;

/*
收藏
 */
public interface CollectService extends IService<Collect> {


    Result addCollect(CollectRequest collect);

    Result deleteCollect(Integer id);

    Result getCollectList();

    Result getCollectByUser(Integer userId);

    Result getCollectBySong(Integer songId);

    Result checkSongCollect(Integer userId, Integer songId);

    Result checkSongListCollect(Integer userId, Integer songListId);
}
