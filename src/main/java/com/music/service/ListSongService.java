package com.music.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.music.entity.ListSong;
import com.music.entity.Song;
import com.music.request.ListSongRequest;
import com.music.result.Result;

import java.util.List;

public interface ListSongService extends IService<ListSong> {
    /**
     * 添加歌曲到歌单
     */
    Result addListSong(ListSongRequest request);

    /**
     * 批量添加歌曲到歌单
     */
    Result batchAddListSong(Integer songListId, List<Integer> songIds);

    /**
     * 从歌单移除歌曲
     */
    Result deleteListSong(Integer songId, Integer songListId);

    /**
     * 查询歌单下的所有歌曲
     */
    Result<List<Song>> getSongsBySongListId(Integer songListId);

    /**
     * 查询歌曲所在的所有歌单ID
     */
    Result<List<Integer>> getSongListIdsBySongId(Integer songId);
}
