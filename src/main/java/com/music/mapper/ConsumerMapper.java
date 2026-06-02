package com.music.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.music.entity.Consumer;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/*
普通用户
 */
public interface ConsumerMapper extends BaseMapper<Consumer> {
    @Select("select * from comsumer where username=#{username}")
    Consumer selectByUsername(@Param("username") String username);
}
