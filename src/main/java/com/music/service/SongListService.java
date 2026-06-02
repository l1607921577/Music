package com.music.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.music.entity.SongList;
import com.music.result.Result;

import java.util.List;

public interface SongListService extends IService<SongList> {
    Result<List<SongList>> listAll();
    Result<SongList> getById(Long id);
    Result<Void> add(SongList songList);
    Result<Void> updateInfo(SongList songList);
    Result<Void> deleteById(Long id);
}
