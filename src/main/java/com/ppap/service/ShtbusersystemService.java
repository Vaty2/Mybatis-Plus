package com.ppap.service;

import com.ppap.domain.Shtbusersystem;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Cyber
* @description 针对表【SHtbUserSystem】的数据库操作Service
* @createDate 2024-09-27 09:11:36
*/
public interface ShtbusersystemService extends IService<Shtbusersystem> {

    String findAllByUserCode(String userCode);

    void checkuserexist(Shtbusersystem shtbUserSystem);
}
