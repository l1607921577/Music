package com.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.music.entity.Collect;
import com.music.entity.Song;
import com.music.entity.SongList;
import com.music.enums.ResultEnum;
import com.music.mapper.CollectMapper;
import com.music.mapper.ConsumerMapper;
import com.music.mapper.SongListMapper;
import com.music.mapper.SongMapper;
import com.music.request.CollectRequest;
import com.music.result.Result;
import com.music.service.CollectService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
import java.util.List;

/*
收藏
 */
@Service
public class CollectServiceImpl extends ServiceImpl<CollectMapper, Collect> implements CollectService {
    @Autowired
    private ConsumerMapper consumerMapper;
    @Autowired
    private SongMapper songMapper;
    @Autowired
    private SongListMapper songListMapper;
    @Autowired
    private CollectMapper collectMapper;
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result addCollect(CollectRequest collectRequest) {
        if(ObjectUtils.isEmpty(collectRequest)){
            return Result.fail(ResultEnum.PARAM_ERROR.getMessage());
        }
        String validate = collectRequest.validate();
        if(validate != null && !validate.isEmpty()){
            return Result.fail(validate);
        }
        //检测用户是否存在
        if(ObjectUtils.isEmpty(consumerMapper.selectById(collectRequest.getUserId()))){
            return Result.fail("用户不存在,无法收藏");
        }

        //校验收藏的内容是否存在（歌曲/歌单二选一）
        Integer songId = collectRequest.getSongId();
        Integer songListId = collectRequest.getSongListId();
        if (songId == null && songListId == null) {
            return Result.fail("歌曲ID和歌单ID不能同时为空");
        }
        /*?*/
        if (songId != null && songListId != null) {
            return Result.fail("只能收藏歌曲或歌单其中一个");
        }
        if(songId != null){
            Song song = songMapper.selectById(songId);
            if (song == null) {
                return Result.fail("歌曲不存在,无法收藏");
            }
        }else {
            SongList songList = songListMapper.selectById(songListId);
            if(songList == null){
                return Result.fail("歌单不存在,无法收藏");
            }
        }
        // 校验是否已经收藏过（避免重复收藏）
        LambdaQueryWrapper<Collect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Collect::getUserId, collectRequest.getUserId());
        if (songId != null) {
            wrapper.eq(Collect::getSongId, songId);
        } else {
            wrapper.eq(Collect::getSongListId, songListId);
        }
        Collect existCollect = collectMapper.selectOne(wrapper);
        if (existCollect != null) {
            return Result.fail("您已经收藏过了");
        }

        //插入收藏记录
        Collect collect = new Collect();
        BeanUtils.copyProperties(collectRequest, collect);
        collect.setCreateTime(LocalDateTime.now());
        collectMapper.insert(collect);
        return Result.success();
    }
    /**
    * 删除*/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result deleteCollect(Integer id){
        Collect collect = collectMapper.selectById(id);
        if(collect == null){
            return Result.fail("收藏记录不存在");
        }
        collectMapper.deleteById(id);
        return Result.success();
    }
    /**
    * 获取所有收藏(管理员ky)
     * */
    @Override
    public Result getCollectList(){
        return Result.success(collectMapper.selectList(null));
    }

    /**
     * 根据用户id查询收藏列表
     * */
    @Override
    public Result getCollectByUser(Integer userId) {
        if(ObjectUtils.isEmpty(consumerMapper.selectById(userId))){
            return Result.fail("用户不存在!");
        }
        // 2. 根据用户ID查询所有收藏记录
        LambdaQueryWrapper<Collect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Collect::getUserId, userId);
        List<Collect> collectList = collectMapper.selectList(wrapper);
        return Result.success(collectList);
    }

    /**
     * 根据歌曲id查询收藏列表
     * */
    @Override
    public Result getCollectBySong(Integer songId) {
        if(ObjectUtils.isEmpty(songMapper.selectById(songId))){
            return Result.fail("歌曲不存在!");
        }
        LambdaQueryWrapper<Collect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Collect::getSongId, songId);
        List<Collect> collectList = collectMapper.selectList(wrapper);
        return Result.success(collectList);
    }

    /**
     * 检查用户是否已收藏某首歌曲
     */
    @Override
    public Result checkSongCollect(Integer userId, Integer songId) {
        //校验用户和歌曲是否存在
        if (ObjectUtils.isEmpty(consumerMapper.selectById(userId))) {
            return Result.fail("用户不存在");
        }
        if (ObjectUtils.isEmpty(songMapper.selectById(songId))) {
            return Result.fail("歌曲不存在");
        }
        //查询是否已收藏
        LambdaQueryWrapper<Collect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Collect::getUserId, userId)
                .eq(Collect::getSongId, songId);
        boolean isCollected = collectMapper.selectCount(wrapper) > 0;
        //返回布尔值结果，前端直接用即可
        return Result.success(isCollected);
    }

    /**
     * 检查用户是否已收藏某个歌单
     */
    @Override
    public Result checkSongListCollect(Integer userId, Integer songListId) {
        if(ObjectUtils.isEmpty(consumerMapper.selectById(userId))){
            return Result.fail("用户不存在");
        }
        if(ObjectUtils.isEmpty(songListMapper.selectById(songListId))){
            return Result.fail("歌单不存在");
        }
        LambdaQueryWrapper<Collect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Collect::getUserId,userId)
                .eq(Collect::getSongListId,songListId);
        boolean isCollected = collectMapper.selectCount(wrapper) > 0;
        return Result.success(isCollected);
    }


}

