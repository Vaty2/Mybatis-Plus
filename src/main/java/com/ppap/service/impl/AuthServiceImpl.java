package com.ppap.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.ppap.domain.MyUserDetail;
import com.ppap.domain.dto.LoginUserDto;
import com.ppap.exception.MyServiceException;
import com.ppap.filter.JwtAuthFilter;
import com.ppap.service.AuthService;
import com.ppap.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @Override
    public String login(LoginUserDto loginUserDto) {
        MyUserDetail myUserDetail = null;

        try {
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(loginUserDto.getUsername(), loginUserDto.getPassword());
            Authentication result = authenticationManager.authenticate(authentication);
            myUserDetail = (MyUserDetail) result.getPrincipal();
        }catch (AuthenticationException exception){
            throw new MyServiceException(401, "username or password is incorrect");
        }
        if (ObjectUtil.isEmpty(myUserDetail)) {
            throw new MyServiceException(401, "username or password is incorrect");
        }
        return jwtUtils.createToken(myUserDetail);
    }
}
