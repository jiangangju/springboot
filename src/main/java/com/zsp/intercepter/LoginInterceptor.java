package com.zsp.intercepter;

import com.zsp.util.JwtUtil;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
@CrossOrigin
public class LoginInterceptor implements HandlerInterceptor {



    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 放行 OPTIONS,浏览器会先发出option请求，检查一下服务器是否启动，再发出对应的请求
        if ("OPTIONS".equals(request.getMethod())) {
            return true;
        }

        // 从请求头获取 Token，前端传入的key是小写，浏览器会自动变成大写，要查看浏览器
        String token = request.getHeader("Mytoken");
        System.out.println("token==================================");
        System.out.println(token);
        // 验证 Token
        if (token == null || JwtUtil.getUserName(token).isEmpty() ) {
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"code\":401,\"msg\":\"未登录或token已过期\"}");
            return false;
        }

        // 把用户信息存入 request，方便后续使用
        request.setAttribute("userLoginName", JwtUtil.getUserName(token));
        return true;
    }
}