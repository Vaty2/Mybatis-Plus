package com.ppap.controller;

import com.ppap.domain.MyUserDetail;
import com.ppap.domain.dto.LoginUserDto;
import com.ppap.domain.respone.Result;
import com.ppap.service.AuthService;
import com.ppap.service.impl.MyUserDetailServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private MyUserDetailServiceImpl myUserDetailService;

    @PostMapping("/login.do")
    public Result login(@RequestBody LoginUserDto loginUserDto) {
        String token = authService.login(loginUserDto);
        return Result.success().put("token",token);
    }

}
