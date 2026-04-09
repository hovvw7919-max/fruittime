package com.competition.login_backend.controller;

import com.competition.login_backend.entity.ApiCode;
import com.competition.login_backend.entity.ApiResponse;
import com.competition.login_backend.mapper.FavoriteMapper;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FavoriteControllerTest {

    @Mock
    private FavoriteMapper favoriteMapper;

    @Mock
    private HttpSession session;

    @InjectMocks
    private FavoriteController favoriteController;

    @Test
    void toggleFavoriteShouldReturnUnauthorizedWhenNotLoggedIn() {
        when(session.getAttribute("LOGIN_USER")).thenReturn(null);

        ApiResponse<String> response = favoriteController.toggleFavorite(1, session);

        assertEquals(ApiCode.UNAUTHORIZED, response.getCode());
        assertEquals("未登录", response.getMessage());
        verify(favoriteMapper, never()).existsFruit(1);
    }

    @Test
    void toggleFavoriteShouldReturnNotFoundWhenFruitMissing() {
        when(session.getAttribute("LOGIN_USER")).thenReturn("alice");
        when(favoriteMapper.existsFruit(99)).thenReturn(false);

        ApiResponse<String> response = favoriteController.toggleFavorite(99, session);

        assertEquals(ApiCode.NOT_FOUND, response.getCode());
        assertEquals("水果不存在", response.getMessage());
    }

    @Test
    void toggleFavoriteShouldAddWhenNotExists() {
        when(session.getAttribute("LOGIN_USER")).thenReturn("alice");
        when(favoriteMapper.existsFruit(2)).thenReturn(true);
        when(favoriteMapper.removeFavorite("alice", 2)).thenReturn(0);

        ApiResponse<String> response = favoriteController.toggleFavorite(2, session);

        assertEquals(ApiCode.SUCCESS, response.getCode());
        assertEquals("收藏成功", response.getMessage());
        verify(favoriteMapper).addFavorite("alice", 2);
    }

    @Test
    void toggleFavoriteShouldRemoveWhenExists() {
        when(session.getAttribute("LOGIN_USER")).thenReturn("alice");
        when(favoriteMapper.existsFruit(2)).thenReturn(true);
        when(favoriteMapper.removeFavorite("alice", 2)).thenReturn(1);

        ApiResponse<String> response = favoriteController.toggleFavorite(2, session);

        assertEquals(ApiCode.SUCCESS, response.getCode());
        assertEquals("已取消收藏", response.getMessage());
        verify(favoriteMapper, never()).addFavorite("alice", 2);
    }
}
