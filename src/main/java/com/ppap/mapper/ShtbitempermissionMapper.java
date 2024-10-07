package com.ppap.mapper;

import com.ppap.domain.Shtbitempermission;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author Cyber
* @description 针对表【SHtbItemPermission】的数据库操作Mapper
* @createDate 2024-09-19 08:36:15
* @Entity com.ppap.domain.Shtbitempermission
*/
public interface ShtbitempermissionMapper extends BaseMapper<Shtbitempermission> {
    @Select("SELECT r.* \n" +
                   "FROM SHtbGroupMaster ur \n" +
                   "JOIN SHtbItemPermission r ON  ur.`id` = r.`id` \n" +
                   "WHERE ur.`id` = #{id} AND r.`deleted` = 0")
    List<Shtbitempermission> findPermissonRoleByUserId(@Param("id") Long id);
}




