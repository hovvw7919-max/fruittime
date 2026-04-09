package com.competition.login_backend.controller; // 注意核对你的包名

import com.competition.login_backend.entity.ApiResponse;
import com.competition.login_backend.entity.Feedback;
import com.competition.login_backend.mapper.FeedbackMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackMapper feedbackMapper;

    // 📩 接收前端发来的留言 (游客访问，不需要登录)
    @PostMapping("/submit")
    public ApiResponse<String> submitFeedback(@Valid @RequestBody Feedback feedback) {
        feedbackMapper.insertFeedback(feedback);
        return ApiResponse.success("提交成功", "店长已收到你的反馈");
    }

    // 📋 留给店长后台查看所有留言的接口
    @GetMapping("/list")
    public ApiResponse<List<Feedback>> getList() {
        return ApiResponse.success(feedbackMapper.getAllFeedbacks());
    }
}