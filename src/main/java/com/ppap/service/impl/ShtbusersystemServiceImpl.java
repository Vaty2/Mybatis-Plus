package com.ppap.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppap.domain.Shtbusersystem;
import com.ppap.service.ShtbusersystemService;
import com.ppap.mapper.ShtbusersystemMapper;
import org.springframework.stereotype.Service;

/**
* @author Cyber
* @description 针对表【SHtbUserSystem】的数据库操作Service实现
* @createDate 2024-09-27 09:11:36
*/
@Service
public class ShtbusersystemServiceImpl extends ServiceImpl<ShtbusersystemMapper, Shtbusersystem>
    implements ShtbusersystemService{

    @Override
    public String findAllByUserCode(String userCode) {
        return "";
    }

    @Override
    public void checkuserexist(Shtbusersystem shtbUserSystem) {

    }
}




