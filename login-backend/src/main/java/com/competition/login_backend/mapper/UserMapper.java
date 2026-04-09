package com.competition.login_backend.mapper;

import com.competition.login_backend.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

// @Mapper 注解告诉 Spring Boot：这个接口是 MyBatis 的数据库小能手，请把它收编！
@Mapper
public interface UserMapper {

    // 🔍 登录功能用的：根据用户名去数据库里找人
    @Select("SELECT * FROM user WHERE username = #{username}")
    User findByUsername(String username);

    // ✍️ 注册功能用的：把新用户存进数据库
    @Insert("INSERT INTO user(username, password) VALUES(#{username}, #{password})")
    void insertUser(User user);

    @Update("UPDATE user SET password = #{password} WHERE username = #{username}")
    void updatePasswordByUsername(String username, String password);

}