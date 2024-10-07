package com.ppap.service;

import com.ppap.domain.Department;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Cyber
* @description 针对表【Department】的数据库操作Service
* @createDate 2024-10-07 09:23:15
*/

@Service
public interface DepartmentService extends IService<Department> {

    List<Department> getAllDepartment();

    List<Department> getDepartmentById();
}
