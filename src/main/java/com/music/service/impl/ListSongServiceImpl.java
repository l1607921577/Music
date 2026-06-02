package com.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.music.entity.ListSong;
import com.music.entity.Song;
import com.music.entity.SongList;
import com.music.mapper.ListSongMapper;
import com.music.mapper.SongListMapper;
import com.music.mapper.SongMapper;
import com.music.request.ListSongRequest;
import com.music.result.Result;
import com.music.service.ListSongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class ListSongServiceImpl extends ServiceImpl<ListSongMapper, ListSong> implements ListSongService {

    @Autowired
    private ListSongMapper listSongMapper;

    @Autowired
    private SongMapper songMapper;

    @Autowired
    private SongListMapper songListMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result addListSong(ListSongRequest request) {
        // 1. 基础参数校验
        String validate = request.validate();
        if (validate != null) {
            return Result.fail(validate);
        }

        // 2. 校验歌曲和歌单是否存在
        Song song = songMapper.selectById(request.getSongId());
        if (ObjectUtils.isEmpty(song)) {
            return Result.fail("歌曲不存在");
        }

        SongList songList = songListMapper.selectById(request.getSongListId());
        if (ObjectUtils.isEmpty(songList)) {
            return Result.fail("歌单不存在");
        }

        // 3. 防重复添加校验
        LambdaQueryWrapper<ListSong> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ListSong::getSongId, request.getSongId())
                .eq(ListSong::getSongListId, request.getSongListId());

        if (listSongMapper.selectCount(wrapper) > 0) {
            return Result.fail("该歌曲已在歌单中");
        }

        // 4. 插入关联记录
        ListSong listSong = new ListSong();
        listSong.setSongId(request.getSongId());
        listSong.setSongListId(request.getSongListId());
        listSongMapper.insert(listSong);

        return Result.success("添加成功");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result batchAddListSong(Integer songListId, List<Integer> songIds) {
        // 1. 参数校验
        if (ObjectUtils.isEmpty(songListId)) {
            return Result.fail("歌单ID不能为空");
        }
        if (CollectionUtils.isEmpty(songIds)) {
            return Result.fail("歌曲ID列表不能为空");
        }

        // 2. 校验歌单是否存在
        SongList songList = songListMapper.selectById(songListId);
        if (ObjectUtils.isEmpty(songList)) {
            return Result.fail("歌单不存在");
        }

        // 3. 批量添加（过滤已存在的歌曲）
        int successCount = 0;
        for (Integer songId : songIds) {
            // 跳过空值
            if (ObjectUtils.isEmpty(songId)) {
                continue;
            }

            // 校验歌曲是否存在
            Song song = songMapper.selectById(songId);
            if (ObjectUtils.isEmpty(song)) {
                continue;
            }

            // 检查是否已添加
            LambdaQueryWrapper<ListSong> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(ListSong::getSongId, songId)
                    .eq(ListSong::getSongListId, songListId);

            if (listSongMapper.selectCount(wrapper) > 0) {
                continue;
            }

            // 插入记录
            ListSong listSong = new ListSong();
            listSong.setSongId(songId);
            listSong.setSongListId(songListId);
            listSongMapper.insert(listSong);
            successCount++;
        }

        return Result.success("批量添加完成，成功添加" + successCount + "首歌曲");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result deleteListSong(Integer songId, Integer songListId) {
        // 1. 参数校验
        if (ObjectUtils.isEmpty(songId)) {
            return Result.fail("歌曲ID不能为空");
        }
        if (ObjectUtils.isEmpty(songListId)) {
            return Result.fail("歌单ID不能为空");
        }

        // 2. 校验关联是否存在
        LambdaQueryWrapper<ListSong> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ListSong::getSongId, songId)
                .eq(ListSong::getSongListId, songListId);

        if (listSongMapper.selectCount(wrapper) == 0) {
            return Result.fail("该歌曲不在此歌单中");
        }

        // 3. 删除关联记录
        listSongMapper.delete(wrapper);
        return Result.success("移除成功");
    }

    @Override
    public Result<List<Song>> getSongsBySongListId(Integer songListId) {
        // 1. 参数校验
        if (ObjectUtils.isEmpty(songListId)) {
            return Result.fail("歌单ID不能为空");
        }

        // 2. 校验歌单是否存在
        SongList songList = songListMapper.selectById(songListId);
        if (ObjectUtils.isEmpty(songList)) {
            return Result.fail("歌单不存在");
        }

        // 3. 查询歌单下的所有歌曲ID
        LambdaQueryWrapper<ListSong> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(ListSong::getSongId)
                .eq(ListSong::getSongListId, songListId);

        List<Integer> songIds = listSongMapper.selectObjs(wrapper)
                .stream()
                .map(obj -> (Integer) obj)
                .collect(Collectors.toList());

        // 4. 根据歌曲ID查询歌曲详情
        List<Song> list = songMapper.selectBatchIds(songIds);
        return Result.success(list);
    }

    @Override
    public Result<List<Integer>> getSongListIdsBySongId(Integer songId) {
        // 1. 参数校验
        if (ObjectUtils.isEmpty(songId)) {
            return Result.fail("歌曲ID不能为空");
        }

        // 2. 校验歌曲是否存在
        Song song = songMapper.selectById(songId);
        if (ObjectUtils.isEmpty(song)) {
            return Result.fail("歌曲不存在");
        }

        // 3. 查询歌曲所在的所有歌单ID
        LambdaQueryWrapper<ListSong> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(ListSong::getSongListId)
                .eq(ListSong::getSongId, songId);

        List<Integer> songListIds = listSongMapper.selectObjs(wrapper)
                .stream()
                .map(obj -> (Integer) obj)
                .collect(Collectors.toList());

        return Result.success(songListIds);
    }
}
