package com.competition.login_backend.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE) // 真正的全宇宙最高优先级！
public class GlobalCorsFilter implements Filter {

    private static final Set<String> ALLOWED_ORIGINS = Set.of(
         "http://localhost:8080",
         "http://127.0.0.1:8080",
         "http://4.230.20.53",
         "http://4.230.20.53:8080"
 );

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletResponse response = (HttpServletResponse) res;
        HttpServletRequest request = (HttpServletRequest) req;

        String origin = request.getHeader("Origin");
        boolean hasOrigin = origin != null && !origin.isBlank();
        boolean allowed = hasOrigin && ALLOWED_ORIGINS.contains(origin);

        if (allowed) {
            response.setHeader("Access-Control-Allow-Origin", origin);
            response.setHeader("Vary", "Origin");
            response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE, PUT");
            response.setHeader("Access-Control-Max-Age", "3600");
            response.setHeader("Access-Control-Allow-Headers", "Content-Type, X-CSRF-Token");
            response.setHeader("Access-Control-Allow-Credentials", "true");
        }

        // 🌟 看到 OPTIONS 探路者，直接给个 200 OK 让他滚蛋，绝对不让他往后走！
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            response.setStatus(allowed || !hasOrigin ? HttpServletResponse.SC_OK : HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        // 盖完章，继续后面的正常流程
        chain.doFilter(req, res);
    }
}
