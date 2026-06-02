package com.music.service.impl;

import com.music.entity.Admin;
import com.music.mapper.AdminMapper;
import com.music.service.AdminService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {
    @Override
    public String login(Admin admin) {
        return null;
    }
}
