package com.competition.login_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import com.competition.login_backend.entity.ApiCode;
import com.competition.login_backend.entity.ApiResponse;
import com.competition.login_backend.entity.User;
import com.competition.login_backend.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ApiResponse<String> register(@Valid @RequestBody User user) {
        String result = userService.register(user);
        if (result.contains("成功")) {
            return ApiResponse.success(result, null);
        }
        return ApiResponse.error(ApiCode.BAD_REQUEST, result);
    }

    // 👇 升级版登录：加入了 HttpSession
    @PostMapping("/login")
    // 🌟 关键修复：加上 @RequestBody (注意 session 前面不用加)
    public ApiResponse<String> login(@Valid @RequestBody User user, HttpSession session) {
        String result = userService.login(user);

        // 如果 service 返回的话里包含“成功”两个字
        if (result.contains("成功")) {
            // 给这个用户发放一张名为 "LOGIN_USER" 的通行证！
            session.setAttribute("LOGIN_USER", user.getUsername());
            return ApiResponse.success(result, null);
        }
        return ApiResponse.error(ApiCode.UNAUTHORIZED, result);
    }
}