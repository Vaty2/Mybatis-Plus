package com.ppap.utils;

import cn.hutool.core.util.ObjectUtil;
import com.ppap.constants.HttpStatus;
import com.ppap.domain.MyUserDetail;
import com.ppap.domain.Shtbgroupdetail;
import com.ppap.exception.MyServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;

public class SecurityUtil {
    public static Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }
    public static MyUserDetail getLoginUser(){
        return (MyUserDetail)getAuthentication().getPrincipal();
    }
    public static Long getUserId() {
        Long id = getLoginUser().getId();
        if (ObjectUtil.isNull(id)) {
            throw new MyServiceException(HttpStatus.FORBIDDEN,"");
        }
        return id;
    }

    public static String getUserName() {
        String username = getLoginUser().getUsername();
        if (ObjectUtil.isNull(username)) {
            throw new MyServiceException(HttpStatus.FORBIDDEN,"");
        }
        return username;
    }

    public static List<Shtbgroupdetail> getShtbgroupdetails() {
        List<Shtbgroupdetail> shtbgroupdetails = getLoginUser().getShtbgroupdetails();
        if (ObjectUtil.isNull(shtbgroupdetails)) {
            throw new MyServiceException(HttpStatus.FORBIDDEN,"");
        }
        return shtbgroupdetails;
    }
}
