package com.music.mapper;

import com.music.entity.Admin;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

/*
管理员
 */
public interface AdminMapper extends BaseMapper<Admin> {
    @Select("select * from admin where username = #{username}")
    Admin selectByUsername(String username);

}
