package com.competition.login_backend.service;

import com.competition.login_backend.entity.User;
import com.competition.login_backend.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    @Test
    void registerShouldRejectDuplicateUsername() {
        User exist = new User();
        exist.setUsername("alice");
        when(userMapper.findByUsername("alice")).thenReturn(exist);

        User incoming = new User();
        incoming.setUsername("alice");
        incoming.setPassword("plain123");

        String result = userService.register(incoming);

        assertEquals("注册失败：用户名已被占用，请换一个！", result);
        verify(userMapper, never()).insertUser(any(User.class));
    }

    @Test
    void registerShouldStoreBcryptHash() {
        when(userMapper.findByUsername("bob")).thenReturn(null);

        User incoming = new User();
        incoming.setUsername("bob");
        incoming.setPassword("plain123");

        String result = userService.register(incoming);

        assertTrue(result.contains("注册成功"));
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userMapper).insertUser(captor.capture());
        User saved = captor.getValue();
        assertNotEquals("plain123", saved.getPassword());
        assertTrue(saved.getPassword().startsWith("$2"));
    }

    @Test
    void loginShouldUpgradeLegacyMd5Password() {
        User exist = new User();
        exist.setUsername("legacy");
        exist.setPassword("76b92334a1118f4b626d952b72e1d4c8");
        when(userMapper.findByUsername("legacy")).thenReturn(exist);

        User incoming = new User();
        incoming.setUsername("legacy");
        incoming.setPassword("plain123");

        String result = userService.login(incoming);

        assertEquals("登录成功！身份验证通过！", result);
        verify(userMapper).updatePasswordByUsername(eq("legacy"), any(String.class));
    }

    @Test
    void loginShouldRejectWrongPasswordForBcrypt() {
        User encoded = new User();
        encoded.setUsername("tom");
        encoded.setPassword("$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy");
        when(userMapper.findByUsername("tom")).thenReturn(encoded);

        User incoming = new User();
        incoming.setUsername("tom");
        incoming.setPassword("wrong");

        String result = userService.login(incoming);

        assertEquals("登录失败：密码错误！", result);
        verify(userMapper, never()).updatePasswordByUsername(any(String.class), any(String.class));
    }
}
