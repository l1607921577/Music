package com.music.controller;

import com.music.entity.Consumer;
import com.music.result.Result;
import com.music.service.ConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;

/*
普通用户
 */

@RestController
@RequestMapping(value = "/consumer",method = RequestMethod.POST)
public class ConsumerController {

    @Autowired
    private ConsumerService consumerService;

    // 登录接口
    @RequestMapping(value = "/login",method = RequestMethod.POST)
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

    //1.点击查找个人信息
    @PostMapping("/personalinfo")
    public Result queryById(HttpSession session){
        Consumer consumer = (Consumer) session.getAttribute("consumer");
        if (consumer == null){
            return Result.fail("用户未登录！");
        }
        return Result.success(consumer);
    }

    //2.修改个人信息
    // 1. 跳转到修改信息页面（回显当前用户信息）
    @GetMapping("/updateUser")
    public ModelAndView toUpdateUser(HttpSession session) {
        ModelAndView mv = new ModelAndView();
        // 获取当前登录用户
        Consumer loginUser = (Consumer) session.getAttribute("consumer");

        if (loginUser == null) {
            // 未登录 → 跳登录页
            mv.setViewName("redirect:/login");
            return mv;
        }

        // 跳修改页面 + 回显当前用户名
        mv.setViewName("updateUser");
        mv.addObject("currentUser", loginUser);
        return mv;
    }

    // 2. 提交修改信息
    @PostMapping("/doUpdateUser")
    public ModelAndView doUpdateUser(String newUsername,
                                     String newPassword,
                                     HttpSession session) {
        ModelAndView mv = new ModelAndView();

        // 调用修改方法
        String result = consumerService.updateConsumer(newUsername, newPassword, session);

        if ("success".equals(result)) {
            // 修改成功 → 跳首页/个人中心（这里跳首页，你可以改成个人中心）
            mv.setViewName("redirect:/index");
            mv.addObject("msg", "修改信息成功！");
        } else {
            // 修改失败 → 回修改页面 + 显示错误提示
            mv.setViewName("updateUser");
            // 回显用户输入的新用户名（避免重新输入）
            mv.addObject("newUsername", newUsername);
            // 错误提示
            mv.addObject("msg", result);
            // 回显当前用户信息
            mv.addObject("currentUser", session.getAttribute("consumer"));
        }
        return mv;
    }

    //3.注册
    @PostMapping("/register")
    public ModelAndView register(String username, String password, String repassword) {
        ModelAndView mv = new ModelAndView();
        String result = consumerService.register(username, password, repassword);

        if ("success".equals(result)) {
            mv.setViewName("login");
            mv.addObject("msg", "注册成功，请登录");
        } else {
            mv.setViewName("register");
            mv.addObject("msg", result);
        }
        return mv;
    }

}

