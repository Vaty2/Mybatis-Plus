package com.ppap.service;

import com.ppap.domain.Shtbstaff;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ppap.domain.vo.SelectEmp;

import java.util.List;

/**
* @author Cyber
* @description 针对表【SHtbStaff】的数据库操作Service
* @createDate 2024-08-30 13:41:20
*/
public interface ShtbstaffService extends IService<Shtbstaff> {

    List<SelectEmp> selectEmpList();

    List<Shtbstaff> selectEmpById(String staffCode);

    String checkEmpExist(Shtbstaff staff);

    String updateEmp(Shtbstaff staff);
}
