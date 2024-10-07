package com.ppap.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName SHtbGroupFunctionType
 */
@TableName(value ="SHtbGroupFunctionType")
@Data
public class Shtbgroupfunctiontype implements Serializable {
    /**
     * 
     */
//    @TableField(value = "ID")
    private Long id;

    /**
     * 
     */
    @TableField(value = "Code")
    private String code;

    /**
     * 
     */
    @TableField(value = "GroupFunctionCode")
    private String groupfunctioncode;

    /**
     * 
     */
    @TableField(value = "GroupFunction")
    private String groupfunction;

    /**
     * 
     */
    @TableField(value = "IsInactive")
    private Boolean isinactive;

    /**
     * 
     */
    @TableField(value = "LastBy")
    private String lastby;

    /**
     * 
     */
    @TableField(value = "LastDate")
    private Date lastdate;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}