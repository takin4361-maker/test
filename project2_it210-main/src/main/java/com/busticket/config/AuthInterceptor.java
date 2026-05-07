package com.busticket.config;

import com.busticket.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

// Bộ lọc kiểm tra quyền tr ước khi vào các trang cấu hình
@Component
public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null && (uri.startsWith("/admin") || uri.startsWith("/staff") || uri.startsWith("/profile"))) {
            response.sendRedirect("/login");
            return false;
        }

        if (uri.startsWith("/admin") && !"ADMIN".equals(user.getRole())) {
            response.sendError(403, "Bạn không có quyền truy cập trang quản trị!");
            return false;
        }

        if (uri.startsWith("/staff") && !("STAFF".equals(user.getRole()) || "ADMIN".equals(user.getRole()))) {
            response.sendError(403, "Chỉ nhân viên mới được truy cập!");
            return false;
        }

        return true;
    }
}