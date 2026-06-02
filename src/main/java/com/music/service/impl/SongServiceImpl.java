package com.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.injector.methods.SelectById;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.music.entity.*;
import com.music.enums.ResultEnum;
import com.music.mapper.*;
import com.music.request.SongRequest;
import com.music.result.Result;
import com.music.service.SongService;
import com.music.utils.SingerConvertUtils;
import com.music.utils.SongConvertUtils;
import com.music.vo.SongVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SongServiceImpl extends ServiceImpl<SongMapper, Song> implements SongService {

    @Autowired
    private SongMapper songMapper;
    @Autowired
    private SingerMapper singerMapper;
    @Autowired
    private ListSongMapper listSongMapper;
    @Autowired
    private CommentMapper commentMapper;
    @Autowired
    private CollectMapper collectMapper;

    /**
     * Transactional事务注解必须保证歌手和歌曲信息插入成功，否则都插入失败
     *
     * @param songRequest 歌手歌曲信息
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result uploadSong(SongRequest songRequest) {

        //参数不能为空
        if (ObjectUtils.isEmpty(songRequest)) {
            return Result.fail(ResultEnum.PARAM_ERROR.getMessage());
        }
        String validate = songRequest.validate();
        if (validate != null && !validate.isEmpty()) {
            return Result.fail(validate);
        }

        //查询歌手是否存在，存在就使用当前歌手id，否则新增歌手
        Singer singer = singerMapper.selectOne(new QueryWrapper<Singer>()
                .eq("name", songRequest.getSingerName()));
        if (ObjectUtils.isEmpty(singer)) {
            singer = SingerConvertUtils.toSinger(songRequest);
            singerMapper.insert(singer);
        }

        //查询歌曲是否存在
        Song song = songMapper.selectOne(new QueryWrapper<Song>()
                .eq("name", songRequest.getSongName()));
        if (!ObjectUtils.isEmpty(song)) {
            return Result.fail("歌曲已存在!");
        }
        song = SongConvertUtils.toSong(songRequest, singer.getId());
        songMapper.insert(song);
        return Result.success();
    }

    /**
     * 根据id删除
     * @param id
     * @return
     */
    @Override
    public Result deleteSong(Integer id) {
        if (ObjectUtils.isEmpty(id)) {
            return Result.fail(ResultEnum.PARAM_ERROR.getMessage());
        }
        Song song = songMapper.selectById(id);
        if (ObjectUtils.isEmpty(song)) {
            return Result.fail("歌曲不存在!");
        }
        //级联删除：先删子表，再删主表
        //删除所有歌单中对应该歌曲的关联记录
        LambdaQueryWrapper<ListSong> listSongWrapper = new LambdaQueryWrapper<>();
        listSongWrapper.eq(ListSong::getSongId, id);
        listSongMapper.delete(listSongWrapper);

        //删除该歌曲的所有评论
        LambdaQueryWrapper<Comment> commentWrapper = new LambdaQueryWrapper<>();
        commentWrapper.eq(Comment::getSongId, id);
        commentMapper.delete(commentWrapper);

        //删除所有用户对该歌曲的收藏记录
        LambdaQueryWrapper<Collect> collectWrapper = new LambdaQueryWrapper<>();
        collectWrapper.eq(Collect::getSongId, id);
        collectMapper.delete(collectWrapper);

        int rows = songMapper.deleteById(id);
        if (rows <= 0) {
            return Result.fail("删除失败!");
        }
        return Result.success();

    }
    /**
     * 更新歌曲和歌手信息
     */
    @Override
    public Result updateSong(SongRequest songRequest) {
        //参数不能为空 需要传id 改操作必须知道改哪条
        if (ObjectUtils.isEmpty(songRequest) || ObjectUtils.isEmpty(songRequest.getId())) {
            return Result.fail(ResultEnum.PARAM_ERROR.getMessage());
        }
        //查询歌曲是否存在 不存在就没有必要改
        Song song = songMapper.selectById(songRequest.getId());
        if (ObjectUtils.isEmpty(song)) {
            return Result.fail("歌曲不存在");
        }

        //查询歌手名是否已存在
        //存在用已有的歌手id  不存在则更新id
        Singer singer = singerMapper.selectOne(new QueryWrapper<Singer>()
                .eq("name", songRequest.getSingerName()));
        if (ObjectUtils.isEmpty(singer)) {
            singer = SingerConvertUtils.toSinger(songRequest);
            singerMapper.insert(singer);
        }
        //把请求里的数据设置到歌曲对象上
        song.setName(songRequest.getSongName());
        song.setIntroduction(songRequest.getSongIntroduction());
        song.setPic(songRequest.getSongPic());
        song.setUrl(songRequest.getSongUrl());
        song.setLyric(songRequest.getSongLyric());
        song.setSingerId(singer.getId()); //更新关联的歌手id

        //执行更新 rows是受影响的行数
        int rows = songMapper.updateById(song);
        if (rows <= 0) {
            return Result.fail("更新失败");
        }
        return Result.success();
    }
    /**
     * 根据id查询单首歌曲
     */
    @Override
    public Result getSongById(Integer id) {
        //参数不能为空
        if (ObjectUtils.isEmpty(id)) {
            return Result.fail(ResultEnum.PARAM_ERROR.getMessage());
        }
        //查询歌曲是否存在
        Song song = songMapper.selectById(id);
        if (ObjectUtils.isEmpty(song)) {
            return Result.fail("歌曲不存在!");
        }
        //根据歌曲里的singerID查询对应歌手
        Singer singer = singerMapper.selectById(song.getSingerId());

        //把song实体 加歌手名 组装成vo返回给前端
        //不直接返回song是因为song里只有singerid 前端需要歌手名
        SongVO vo = new SongVO();
        vo.setId(song.getId());
        vo.setName(song.getName());
        vo.setIntroduction(song.getIntroduction());
        vo.setPic(song.getPic());
        vo.setLyric(song.getLyric());
        vo.setUrl(song.getUrl());
        vo.setCreateTime(song.getCreateTime());
        vo.setSingerName(singer == null ? "未知歌手" : singer.getName());//歌手可能被删除

        return Result.success(vo);
    }

    @Override
    public Result getSongList(Integer current, Integer size) {
        //创建分页对象 传入第几页和每条页数
        Page<Song> page = new Page<>(current, size);

        //分页查询
        Page<Song> songPage = songMapper.selectPage(page, null);

        //遍历组装VO 加上歌手名
        List<SongVO> voList = songPage.getRecords().stream().map(song -> {
            SongVO vo = new SongVO();
            vo.setId(song.getId());
            vo.setName(song.getName());
            vo.setIntroduction(song.getIntroduction());
            vo.setPic(song.getPic());
            vo.setLyric(song.getLyric());
            vo.setUrl(song.getUrl());
            vo.setCreateTime(song.getCreateTime());
            Singer singer = singerMapper.selectById(song.getSingerId());
            vo.setSingerName(singer == null ? "未知歌手" : singer.getName());
            return vo;
        }).collect(Collectors.toList());

        //组装分页结果返回
        HashMap<String, Object> result = new HashMap<>();
        result.put("total", songPage.getTotal());//总条数
        result.put("pages", songPage.getPages());//总页数
        result.put("current", songPage.getCurrent());//当前页
        result.put("list", voList); //当前数据页

        return Result.success(result);
    }


}
