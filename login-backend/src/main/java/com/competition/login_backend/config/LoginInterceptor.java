package com.competition.login_backend.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component // 🌟 极其关键的工牌：必须紧贴着 class 这一行！
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        // 1. 遇到浏览器的 OPTIONS 跨域探路请求，直接无条件放行！
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 2. 保安要求出示通行证 (检查 Session)
        HttpSession session = request.getSession();
        Object user = session.getAttribute("LOGIN_USER");

        // 3. 检查通行证上有没有名字
        if (user == null) {
            // 🚨 抓到潜入者！没有通行证！
            System.out.println("🚨 拦截到非法访问请求，已强制遣返至登录页！");

            // 直接把他一脚踹回大门 (index.html)
            response.sendRedirect("/index.html");
            return false; // false 代表拦截，绝对不放行
        }

        // 4. 有通行证，保安敬礼放行
        return true;
    }
}