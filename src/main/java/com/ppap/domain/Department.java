package com.ppap.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName Department
 */
@TableName(value ="Department")
@Data
public class Department implements Serializable {
    /**
     * 
     */
    @TableId(value = "ID", type = IdType.AUTO)
    private Integer id;

    /**
     * 
     */
    @TableField(value = "DepartmentCode")
    private String departmentCode;

    /**
     * 
     */
    @TableField(value = "CompanyCode")
    private String companyCode;

    /**
     * 
     */
    @TableField(value = "BranchCode")
    private String branchCode;

    /**
     * 
     */
    @TableField(value = "Department")
    private String department;

    /**
     * 
     */
    @TableField(value = "ISInactive")
    private Boolean isinActive;

    /**
     * 
     */
    @TableField(value = "LangCode")
    private String langCode;

    /**
     * 
     */
    @TableField(value = "LastBy")
    private String lastBy;

    /**
     * 
     */
    @TableField(value = "LastDate")
    private Date lastDate;

    /**
     * 
     */
    @TableField(value = "ISdeleted")
    private Boolean isDeleted;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}