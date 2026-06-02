package com.music.service;

import com.music.request.SongRequest;
import com.music.result.Result;

public interface SongService {

    /**
     * 上传歌手歌曲信息
     * @param songRequest 歌手歌曲信息
     * @return
     */
    Result uploadSong(SongRequest songRequest);

    Result deleteSong(Integer id);

    Result updateSong(SongRequest songRequest);

    Result getSongById(Integer id);

    Result getSongList(Integer current, Integer size);
}
