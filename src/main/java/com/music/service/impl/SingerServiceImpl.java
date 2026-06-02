package com.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.music.entity.Singer;
import com.music.enums.ResultEnum;
import com.music.mapper.SingerMapper;
import com.music.mapper.SongMapper;
import com.music.request.SingerRequest;
import com.music.result.Result;
import com.music.service.SingerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import com.music.entity.Song;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
@Service
public class SingerServiceImpl extends ServiceImpl<SingerMapper, Singer> implements SingerService {
    @Autowired
    private SingerMapper singerMapper;
    @Autowired
    private SongMapper songMapper;

    @Transactional(rollbackFor = Exception.class)
    /**
     * 删除
     * @param id
     */
    @Override
    public Result deleteSinger(Integer id) {
        if (ObjectUtils.isEmpty(id)) {
            return Result.fail(ResultEnum.PARAM_ERROR.getMessage());
        }
        Singer singer = singerMapper.selectById(id);
        if (ObjectUtils.isEmpty(singer)) {
            return Result.fail("歌手不存在");
        }

        Long songCount = songMapper.selectCount(
                new QueryWrapper<Song>().eq("singer_id", id)
        );
        if (songCount > 0) {
            return Result.fail("该歌手下还有歌曲,请先删除歌曲!");
        }


        int rows = singerMapper.deleteById(id);
        if (rows <= 0) {
            return Result.fail("删除失败!");
        }
        return Result.success();
    }

    /**
     * 查找单个
     * @param id
     * @return
     */
    @Override
    public Result selectSinger(Integer id) {
        //第一步：参数校验
        if(ObjectUtils.isEmpty(id)) {
            return Result.fail(ResultEnum.PARAM_ERROR.getMessage());
        }
        // 第二步：查询歌手是否存在
        Singer singer = singerMapper.selectById(id);
        if (ObjectUtils.isEmpty(singer)) {
            return Result.fail("歌手不存在");
        }
        // 第三步：返回歌手数据
        return Result.success(singer);
    }


}
