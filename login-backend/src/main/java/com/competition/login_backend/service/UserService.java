package com.competition.login_backend.service;

import com.competition.login_backend.entity.User;
import com.competition.login_backend.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.DigestUtils;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    private boolean isLegacyMd5Hash(String value) {
        return value != null && value.matches("^[a-fA-F0-9]{32}$");
    }

    // ✍️ 处理注册的逻辑
    public String register(User user) {
        User existUser = userMapper.findByUsername(user.getUsername());
        if (existUser != null) {
            return "注册失败：用户名已被占用，请换一个！";
        }

        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);

        userMapper.insertUser(user);
        return "注册成功！您的密码已进行最高级别加密！";
    }

    // 🔍 处理登录的逻辑
    public String login(User user) {
        User existUser = userMapper.findByUsername(user.getUsername());
        if (existUser == null) {
            return "登录失败：用户不存在，请先注册！";
        }

        String rawPassword = user.getPassword();
        String storedPassword = existUser.getPassword();

        if (isLegacyMd5Hash(storedPassword)) {
            String md5Password = DigestUtils.md5DigestAsHex(rawPassword.getBytes());
            if (!storedPassword.equals(md5Password)) {
                return "登录失败：密码错误！";
            }

            String upgradedHash = passwordEncoder.encode(rawPassword);
            userMapper.updatePasswordByUsername(existUser.getUsername(), upgradedHash);
            return "登录成功！身份验证通过！";
        }

        if (!passwordEncoder.matches(rawPassword, storedPassword)) {
            return "登录失败：密码错误！";
        }

        return "登录成功！身份验证通过！";
    }
}