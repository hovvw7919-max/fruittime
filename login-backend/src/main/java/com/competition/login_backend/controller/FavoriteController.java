package com.competition.login_backend.controller;

import com.competition.login_backend.entity.ApiCode;
import com.competition.login_backend.entity.ApiResponse;
import com.competition.login_backend.mapper.FavoriteMapper;
import jakarta.servlet.http.HttpSession;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/fav")
public class FavoriteController {

    @Autowired
    private FavoriteMapper favoriteMapper;

    @PostMapping("/toggle/{fruitId}")
    @Transactional
    public ApiResponse<String> toggleFavorite(@PathVariable Integer fruitId, HttpSession session) {
        String username = (String) session.getAttribute("LOGIN_USER");
        if (username == null) return ApiResponse.error(ApiCode.UNAUTHORIZED, "未登录"); // 没通行证，拦截！

        if (fruitId == null || fruitId <= 0) {
            return ApiResponse.error(ApiCode.BAD_REQUEST, "fruitId 非法");
        }

        if (!favoriteMapper.existsFruit(fruitId)) {
            return ApiResponse.error(ApiCode.NOT_FOUND, "水果不存在");
        }

        int removedRows = favoriteMapper.removeFavorite(username, fruitId);
        if (removedRows > 0) {
            return ApiResponse.success("已取消收藏", null);
        }

        try {
            favoriteMapper.addFavorite(username, fruitId);
            return ApiResponse.success("收藏成功", null);
        } catch (DuplicateKeyException ex) {
            // High-concurrency fallback when unique index (username, fruit_id) exists.
            return ApiResponse.success("收藏成功", null);
        }
    }
}