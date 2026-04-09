package com.competition.login_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication 是 Spring Boot 的核心神仙注解
// 它会自动扫描这个类所在包（com.competition.login_backend）以及所有子包下的代码
@SpringBootApplication
public class LoginBackendApplication {

    public static void main(String[] args) {
        // 这一行是真正启动整个后端项目的心脏
        SpringApplication.run(LoginBackendApplication.class, args);

        // 启动成功后，在控制台打印一句激励我们自己的话！
        System.out.println("====== 后端服务已在 8080 端口启动成功！ ======");
    }

}