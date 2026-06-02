package com.music.config;

import com.music.interceptor.LoginIntercepter;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//@Configuration
//拦截器设置
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginIntercepter())
                .addPathPatterns("/**")  //拦截 controller层下所有请求
                .excludePathPatterns("/consumer/login","/consumer/register","login.html","register.html"); //放行/login下的请求
    }
}
