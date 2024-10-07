package com.ppap.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppap.domain.Department;
import com.ppap.service.DepartmentService;
import com.ppap.mapper.DepartmentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Cyber
* @description 针对表【Department】的数据库操作Service实现
* @createDate 2024-10-07 09:23:15
*/

@Service
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department>
    implements DepartmentService{

    @Autowired
    public DepartmentMapper departmentMapper;

    public List<Department> getAllDepartment() {
        return departmentMapper.selectList(null);
    }

    @Override
    public List<Department> getDepartmentById() {
        return List.of();
    }

    public Department getDepartmentById(Long id) {
        return departmentMapper.selectById(id);
    }

    public List<Department> getDepartmentByName(String name) {
        QueryWrapper<Department> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("name", name);
        return departmentMapper.selectList(queryWrapper);
    }

}




