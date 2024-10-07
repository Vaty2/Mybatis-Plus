package com.ppap.service;

import com.ppap.domain.dto.LoginUserDto;

public interface AuthService {
    String login(LoginUserDto loginUserDto);
}
