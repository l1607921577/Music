package com.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.music.entity.Rank;
import com.music.mapper.RankMapper;
import com.music.request.RankRequest;
import com.music.result.Result;
import com.music.service.RankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class RankServiceImpl extends ServiceImpl<RankMapper, Rank> implements RankService {

    @Autowired
    private RankMapper rankMapper;

    @Override
    public Result addRank(RankRequest rankRequest) {
        // 参数校验
        if (rankRequest.getName() == null || rankRequest.getName().trim().isEmpty()) {
            return Result.fail("排行榜名称不能为空");
        }
        if (rankRequest.getIntroduction() == null || rankRequest.getIntroduction().trim().isEmpty()) {
            return Result.fail("排行榜介绍不能为空");
        }

        // 检查名称是否已存在
        LambdaQueryWrapper<Rank> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Rank::getName, rankRequest.getName());
        Rank existingRank = rankMapper.selectOne(wrapper);
        if (existingRank != null) {
            return Result.fail("排行榜名称已存在");
        }

        // 创建排行榜实体
        Rank rank = new Rank();
        rank.setName(rankRequest.getName());
        rank.setIntroduction(rankRequest.getIntroduction());

        // 保存
        int saved = rankMapper.insert(rank);
        if (saved >0) {
            return Result.success(rank);
        } else {
            return Result.fail("添加排行榜失败");
        }
    }

    @Override
    public Result deleteRank(Integer id) {
        if (id == null) {
            return Result.fail("排行榜ID不能为空");
        }

        // 检查是否存在
        Rank rank = rankMapper.selectById(id);
        if (rank == null) {
            return Result.fail("排行榜不存在");
        }

        // 删除
        int deleted = rankMapper.deleteById (id);
        if (deleted > 0) {
            return Result.success();
        } else {
            return Result.fail("删除排行榜失败");
        }
    }

    @Override
    public Result updateRank(Integer id, RankRequest rankRequest) {
        if (id == null) {
            return Result.fail("排行榜ID不能为空");
        }

        // 检查是否存在
        Rank rank = rankMapper.selectById(id);
        if (rank == null) {
            return Result.fail("排行榜不存在");
        }

        // 参数校验
        if (rankRequest.getName() != null && !rankRequest.getName().trim().isEmpty()) {
            // 如果修改名称，检查是否与其他排行榜重名
            LambdaQueryWrapper<Rank> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Rank::getName, rankRequest.getName())
                    .ne(Rank::getId, id);
            Rank existingRank = rankMapper.selectOne(wrapper);
            if (existingRank != null) {
                return Result.fail("排行榜名称已存在");
            }
            rank.setName(rankRequest.getName());
        }

        if (rankRequest.getIntroduction() != null && !rankRequest.getIntroduction().trim().isEmpty()) {
            rank.setIntroduction(rankRequest.getIntroduction());
        }

        // 更新
        int updated = rankMapper.updateById(rank);
        if (updated == 1) {
            return Result.success(rank);
        } else {
            return Result.fail("更新排行榜失败");
        }
    }

    @Override
    public Result getAllRanks() {
        LambdaQueryWrapper<Rank> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Rank::getCreateTime);
        List<Rank> ranks = rankMapper.selectList(wrapper);
        return Result.success(ranks);
    }

    @Override
    public Result getRankById(Integer id) {
        if (id == null) {
            return Result.fail("排行榜ID不能为空");
        }

        Rank rank = this.getById(id);
        if (rank == null) {
            return Result.fail("排行榜不存在");
        }
        return Result.success(rank);
    }

    @Override
    public Result searchRanksByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return Result.fail("搜索关键词不能为空");
        }

        LambdaQueryWrapper<Rank> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(Rank::getName, name)
                .orderByDesc(Rank::getCreateTime);
        List<Rank> ranks = rankMapper.selectList(wrapper);
        return Result.success(ranks);
    }
}