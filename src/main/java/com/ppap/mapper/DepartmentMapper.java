package com.ppap.mapper;

import com.ppap.domain.Department;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author Cyber
* @description 针对表【Department】的数据库操作Mapper
* @createDate 2024-10-07 09:23:15
* @Entity com.ppap.domain.Department
*/

@Mapper
public interface DepartmentMapper extends BaseMapper<Department> {

    @Select("SELECT * FROM Department WHERE Department_code = #{DepartmentCode}")
    List<Department> findByDepartmentCode(String DepartmentCode);
}




