package com.competition.login_backend.controller;

import com.competition.login_backend.entity.ApiResponse;
import com.competition.login_backend.entity.Recommendation;
import com.competition.login_backend.mapper.RecommendationMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/recommend") // 这个收发室的专属地址前缀
@org.springframework.validation.annotation.Validated
public class RecommendationController {

    @Autowired
    private RecommendationMapper mapper;

    // 👇 前台吃货用的：提交情报
    @PostMapping("/add")
    public ApiResponse<String> add(@Valid Recommendation rec) {
        mapper.insert(rec);
        return ApiResponse.success("提交成功", "店长已收到你的水果推荐");
    }

    // 👇 后台店长用的：偷看信箱
    @GetMapping("/all")
    public ApiResponse<List<Recommendation>> getAll() {
        return ApiResponse.success(mapper.findAll());
    }

    // 👇 后台店长用的：阅后即焚
    @DeleteMapping("/delete/{id}")
    public ApiResponse<String> delete(@PathVariable @Min(value = 1, message = "推荐ID必须大于0") Integer id) {
        mapper.deleteById(id);
        return ApiResponse.success("删除成功", null);
    }
}