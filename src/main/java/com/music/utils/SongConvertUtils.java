package com.music.utils;

import com.music.entity.Song;
import com.music.request.SongRequest;
import org.springframework.util.ObjectUtils;

public class SongConvertUtils {

    /**
     * SongRequest 转 Song
     */
    public static Song toSong(SongRequest request , Integer id) {
        if (request == null) {
            return null;
        }

        Song song = new Song();
        song.setPic(request.getSongPic());
        song.setName(request.getSongName());
        song.setIntroduction(request.getSongIntroduction());
        song.setLyric(request.getSongLyric());
        song.setSingerId(request.getId());
        if (!ObjectUtils.isEmpty(id)) {
            song.setSingerId(id);
        }
        song.setUrl(request.getSongUrl());
        return song;
    }
}
