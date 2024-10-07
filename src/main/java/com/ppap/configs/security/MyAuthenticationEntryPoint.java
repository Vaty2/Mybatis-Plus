package com.ppap.configs.security;

import com.alibaba.fastjson2.JSON;
import com.ppap.constants.HttpStatus;
import com.ppap.domain.respone.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;

public class MyAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(final HttpServletRequest request, final HttpServletResponse response,
                         final AuthenticationException authException) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setStatus(HttpStatus.SUCCESS);
        response.getWriter().write(JSON.toJSONString(Result.error(
                HttpStatus.UNAUTHORIZED,"You are not logged in or your account has expired.")));
    }
}
