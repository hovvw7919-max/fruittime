package com.competition.login_backend.config;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Configuration;

import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // 告诉 Spring Boot，这是大楼的系统配置文件
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private LoginInterceptor loginInterceptor; // 把刚才拿到工牌的保安队长叫过来

    // 🌟 2. 划定保安的巡逻区域
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                // 告诉保安：死守下面这三个核心区域！(根据你之前的截图保留)
                .addPathPatterns("/home.html")      // 后台网页
                .addPathPatterns("/fruit/add")      // 进货接口
            .addPathPatterns("/fruit/delete/**") // 下架接口
            .addPathPatterns("/feedback/list"); // 留言管理列表
        // 如果你有其他需要登录才能访问的接口，继续在这里加 .addPathPatterns("...")
    }
}