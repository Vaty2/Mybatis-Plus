package com.ppap.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ppap.domain.MyUserDetail;
import com.ppap.domain.Shtbgroupdetail;
import com.ppap.domain.Shtbitempermission;
import com.ppap.domain.Shtbusersystem;
import com.ppap.exception.MyServiceException;
import com.ppap.mapper.ShtbgroupdetailMapper;
import com.ppap.mapper.ShtbitempermissionMapper;
import com.ppap.mapper.ShtbusersystemMapper;
import com.ppap.service.ShtbusersystemService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MyUserDetailServiceImpl implements UserDetailsService {

    private final ShtbusersystemService shtbusersystemService;
    private final ShtbitempermissionMapper shtbitempermissionMapper;
    private final ShtbgroupdetailMapper htbgroupdetailMapper;
    private final ShtbusersystemMapper shtbusersystemMapper;
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        LambdaQueryWrapper<Shtbusersystem> queryWrapper = new LambdaQueryWrapper<>();
//        queryWrapper.eq(Shtbusersystem::getUserName, username);
//        Shtbusersystem shtbusersystem = shtbusersystemMapper.selectOne(queryWrapper);
//
//        if(shtbusersystem == null) {
//            throw new UsernameNotFoundException(username);
//        }
//        return org.springframework.security.core.userdetails.User
//                .withUsername(shtbusersystem.getUserName())
//                .password(shtbusersystem.getPassword())
////                .roles(shtbusersystem.getRoles().split(",")) // Assumes roles are stored as comma-separated values
//                .build();
//    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       Shtbusersystem user = shtbusersystemService.getOne(
               new LambdaQueryWrapper<Shtbusersystem>().eq(Shtbusersystem::getUsername, username));
       List<Shtbitempermission> permissions = shtbitempermissionMapper.findPermissonRoleByUserId(user.getId());
       List<Shtbgroupdetail> shtbgroupdetails = htbgroupdetailMapper
               .findMenusByRoleIds(permissions.stream()
                       .map(Shtbitempermission::getFunctioncode).toList());
        if (ObjectUtil.isEmpty(shtbgroupdetails)) {
            throw new MyServiceException(401,"abc");
        }
        MyUserDetail myUserDetail = new MyUserDetail();
        myUserDetail.setShtbusersystem(user);
        myUserDetail.setPermissions(permissions);
        myUserDetail.setShtbgroupdetails(shtbgroupdetails);
        return myUserDetail;
    }

}
