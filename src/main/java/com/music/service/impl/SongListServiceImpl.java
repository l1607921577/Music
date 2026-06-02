package com.music.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.music.entity.SongList;
import com.music.mapper.SongListMapper;
import com.music.result.Result;
import com.music.service.SongListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SongListServiceImpl extends ServiceImpl<SongListMapper, SongList> implements SongListService {
    @Autowired
    private SongListMapper songListMapper;

    @Override
    public Result<List<SongList>> listAll() {
        return Result.success(list());
    }

    @Override
    public Result<SongList> getById(Long id) {

        SongList songList = songListMapper.selectById(id);
        if (songList == null) {
            return Result.fail("歌单不存在");
        }
        return Result.success(songList);
    }

    @Override
    public Result<Void> add(SongList songList) {
        if (songList.getName() == null || songList.getName().trim().isEmpty()) {
            return Result.fail("歌单名称不能为空");
        }
        save(songList);
        return Result.success();
    }

    @Override
    public Result<Void> updateInfo(SongList songList) {
        // 只允许修改 name / intro / cover
        SongList db = getById(songList.getId());
        if (db == null) {
            return Result.fail("歌单不存在");
        }
        db.setName(songList.getName());
        db.setIntroduction(songList.getIntroduction());
        db.setPic(songList.getPic());
        updateById(db);
        return Result.success();
    }

    @Override
    public Result<Void> deleteById(Long id) {
        removeById(id);
        return Result.success();
    }
}
