package com.music.utils;

import com.music.entity.Singer;
import com.music.request.SongRequest;

public class SingerConvertUtils {

         /**
     * SongRequest 转 Singer
     */
    public static Singer toSinger(SongRequest request) {
        if (request == null) {
            return null;
        }
        Singer singer = new Singer();
        singer.setId(request.getId());
        singer.setPic(request.getSingerPic());
        singer.setName(request.getSingerName());
        singer.setIntroduction(request.getSingerIntroduction());
        return singer;
    }

}
