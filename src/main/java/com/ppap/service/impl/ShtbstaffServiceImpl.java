package com.ppap.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppap.domain.Shtbstaff;
import com.ppap.domain.vo.SelectEmp;
import com.ppap.service.ShtbstaffService;
import com.ppap.mapper.ShtbstaffMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
* @author Cyber
* @description 针对表【SHtbStaff】的数据库操作Service实现
* @createDate 2024-08-30 13:41:20
*/

@Service
public class ShtbstaffServiceImpl extends ServiceImpl<ShtbstaffMapper, Shtbstaff>
    implements ShtbstaffService{

    private ShtbstaffMapper shtbstaffMapper;

    @Autowired
    public void setHtbstaffMapper(ShtbstaffMapper shtbstaffMapper) {

        this.shtbstaffMapper = shtbstaffMapper;
    }

    @Override
    public List<SelectEmp> selectEmpList() {
        LambdaQueryWrapper<Shtbstaff> qw = new LambdaQueryWrapper<>();
        qw.select(Shtbstaff::getStaffCode,Shtbstaff::getLatanName);
        List<Shtbstaff> staffs = list(qw);
        ArrayList<SelectEmp> list = new ArrayList<>();
        for (Shtbstaff staff : staffs) {
            SelectEmp selectEmp = new SelectEmp(staff);
            list.add(selectEmp);
        }
        return list;
    }

    @Override
    public List<Shtbstaff> selectEmpById(String staffCode) {
        LambdaQueryWrapper<Shtbstaff> qw = new LambdaQueryWrapper<>();
        qw.eq(Shtbstaff::getStaffCode, staffCode);
        Shtbstaff shtbstaff = getById(staffCode);
        return List.of();
    }

    @Override
    public String checkEmpExist(Shtbstaff staff) {
        List<Shtbstaff> staffexisting = baseMapper.selectList(
                new QueryWrapper<Shtbstaff>()
                        .eq("staffCode", staff.getStaffCode())
                        .or()
                        .eq("LatanName", staff.getLatanName()));

        for (Shtbstaff st : staffexisting) {
            if (st.getStaffCode().equals(staff.getStaffCode())) {
                return "Staff already exist";
            }
        }
        baseMapper.insert(staff);
        return "Staff added Successfully";
    }

    /**
     * @param staff
     * @return
     */
    @Override
    public String updateEmp(Shtbstaff staff) {

        Shtbstaff exsitingemp = baseMapper.selectById(staff.getStaffCode());

        if (exsitingemp != null) {
            return  "Staff with ID " + staff.getStaffCode()+ " does not exist!";
        }
        int result = baseMapper.updateById(staff);
        if (result > 0) {
            return "Staff updated Successfully";
        }else {
            return "Staff update failed";
        }
    }

}




