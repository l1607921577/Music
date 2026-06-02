package com.music.service;

import com.music.entity.Admin;
import com.baomidou.mybatisplus.extension.service.IService;

public interface AdminService extends IService<Admin> {
    /**
     * 管理员登录
     */
    String login(Admin admin);
}
