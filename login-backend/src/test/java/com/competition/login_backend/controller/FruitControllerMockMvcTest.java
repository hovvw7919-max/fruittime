package com.competition.login_backend.controller;

import com.competition.login_backend.config.GlobalExceptionHandler;
import com.competition.login_backend.entity.Fruit;
import com.competition.login_backend.mapper.FruitMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class FruitControllerMockMvcTest {

    @Mock
    private FruitMapper fruitMapper;

    @InjectMocks
    private FruitController fruitController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(fruitController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void getAllShouldReturnApiResponseWithFruitList() throws Exception {
        Fruit apple = new Fruit();
        apple.setId(1);
        apple.setName("苹果");
        apple.setSeason("9-11月");

        when(fruitMapper.findAll()).thenReturn(List.of(apple));

        mockMvc.perform(get("/fruit/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0))
                .andExpect(jsonPath("$.data[0].id").value(1))
                .andExpect(jsonPath("$.data[0].name").value("苹果"));
    }

    @Test
    void likeShouldIncrementAndReturnSuccessEnvelope() throws Exception {
        mockMvc.perform(post("/fruit/like/2")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0))
                .andExpect(jsonPath("$.message").value("点赞成功"));

        verify(fruitMapper).incrementLikes(2);
    }
}
