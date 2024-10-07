package com.ppap.utils;

import cn.hutool.core.util.ObjectUtil;
import com.ppap.constants.CacheConstants;
import io.jsonwebtoken.Claims;
import com.ppap.domain.MyUserDetail;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
public class JwtUtils {

    private final String secret = "skjafhfushdf";

    @Autowired
    private RedisCacheUtil redisCacheUtil;

    public String createToken(MyUserDetail myUserDetail) {
        String token = UUID.randomUUID().toString().replaceAll("-", "");
        myUserDetail.setToken(token);
        Map<String,Object> claims = new HashMap<>();
        claims.put("user", myUserDetail);
        //Refresh token

        refreshToken(myUserDetail);
        return Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.ES512,secret)
                .compact();
    }
    public Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody();
    }

    public Object getLoginUser(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (StringUtils.isNotEmpty(token)) {
            Claims claims = parseToken(token);
            String parseToken = (String) claims.get("token");
            MyUserDetail myUserDetail =  redisCacheUtil.getCacheObject(CacheConstants.LOGIN_USER_KEY + parseToken);
            if (ObjectUtil.isNull(myUserDetail)) {
                return null;
            }
            long longinTime = myUserDetail.getLoginTime();
            long currentTimeMillis = System.currentTimeMillis();
            long millis = currentTimeMillis /1000/60 - longinTime /1000/60;
            if (millis >20) {
                refreshToken(myUserDetail);
            }
            return myUserDetail;
        }
        return null;
    }
    private void refreshToken(MyUserDetail myUserDetail) {
        myUserDetail.setLoginTime(System.currentTimeMillis());
        redisCacheUtil.setCacheObject(CacheConstants.LOGIN_USER_KEY + myUserDetail.getToken(),myUserDetail,30, TimeUnit.MINUTES);
        log.info("key ===> {}",CacheConstants.LOGIN_USER_KEY + myUserDetail.getToken());
        log.info("user detail ===> {}",myUserDetail);
    }
}


