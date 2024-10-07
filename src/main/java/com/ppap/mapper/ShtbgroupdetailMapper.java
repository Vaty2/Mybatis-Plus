package com.ppap.mapper;

import com.ppap.domain.Shtbgroupdetail;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author Cyber
* @description 针对表【SHtbGroupDetail】的数据库操作Mapper
* @createDate 2024-09-19 08:36:15
* @Entity com.ppap.domain.Shtbgroupdetail
*/
public interface ShtbgroupdetailMapper extends BaseMapper<Shtbgroupdetail> {

    @Select("<script>" +
            "SELECT m.*,rm.`id`\n" +
            "FROM SHtbGroupMaster rm JOIN shtbgroupdetail m ON rm.`id` = m.`id`\n" +
            "WHERE rm.`id` IN " +
            "<foreach item='item' index='index' collection='list' open='(' separator=',' close=')'>" +
            "#{item}" +
            "</foreach>" +
            "</script>")
    List<Shtbgroupdetail> findMenusByRoleIds(List<String> list);
}




