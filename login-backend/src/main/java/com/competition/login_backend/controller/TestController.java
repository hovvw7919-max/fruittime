package com.competition.login_backend.controller;

import com.competition.login_backend.entity.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
@RestController
public class TestController {

    @GetMapping("/ping")
    public ApiResponse<Map<String, String>> ping() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "历经千辛万苦，Spring Boot 终于跑起来了！");
        return ApiResponse.success(response);
    }
}