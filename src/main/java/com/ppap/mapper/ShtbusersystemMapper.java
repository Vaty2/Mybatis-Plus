package com.ppap.mapper;

import com.ppap.domain.Shtbusersystem;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ppap.domain.dto.LoginUserDto;

/**
* @author Cyber
* @description 针对表【SHtbUserSystem】的数据库操作Mapper
* @createDate 2024-09-27 09:11:36
* @Entity com.ppap.domain.Shtbusersystem
*/
public interface ShtbusersystemMapper extends BaseMapper<Shtbusersystem> {

    LoginUserDto getUserDetails(String username);
}




