package com.music.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.music.entity.Consumer;
import com.music.result.Result;

import javax.servlet.http.HttpSession;

/*
用户
 */
public interface ConsumerService extends IService<Consumer> {
    //登录方法
    Consumer login(String username,String password);

    //用户注册
    String register(String username,String password,String repassword);

    //修改用户信息
    String updateConsumer(String newUsername, String newPassword, HttpSession session);
}
