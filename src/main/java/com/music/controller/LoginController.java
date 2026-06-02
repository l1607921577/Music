package com.music.controller;

import com.music.entity.Consumer;
import com.music.result.Result;
import com.music.service.ConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/*
普通用户
 */
@RestController
@RequestMapping("/MusicDB/api")
@CrossOrigin(origins = "*")
public class LoginController {
    @Autowired
    private ConsumerService consumerService;

    // 登录接口
    @PostMapping("/login")
    public Result login(@RequestBody Consumer login, HttpSession session) {
        String username = login.getUsername();
        String password = login.getPassword();

        try {
            Consumer consumer = consumerService.login(username, password);
            // 登录成功：把用户信息存到 Session（前后端不分离的简单方案）
            session.setAttribute("consumer", consumer);
            return Result.success(consumer);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    // 退出登录接口
    @RequestMapping("/logout")
    public Result logout(HttpSession session) {
        session.removeAttribute("consumer");
        return Result.success("退出成功");
    }
}

