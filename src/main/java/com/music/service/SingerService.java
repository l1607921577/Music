package com.music.service;

import com.music.result.Result;

public interface SingerService {
    Result deleteSinger(Integer id);

    Result selectSinger(Integer id);
}
