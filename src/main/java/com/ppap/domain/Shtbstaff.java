package com.ppap.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName SHtbStaff
 */
@TableName(value ="shtbStaff")
@Data
public class Shtbstaff implements Serializable {
    /**
     * 
     */
//    @TableField(value = "ID")
    @TableId(type = IdType.AUTO,value = "ID")
    private Long id;

    /**
     * 
     */
    @TableField(value = "StaffCode")
    private String staffCode;

    /**
     * 
     */
    @TableField(value = "Photo")
    private Object photo;

    /**
     * 
     */
    @TableField(value = "FullName")
    private String fullName;

    /**
     * 
     */
    @TableField(value = "LatanName")
    private String latanName;

    /**
     * 
     */
    @TableField(value = "GenderCode")
    private String genderCode;

    /**
     * 
     */
    @TableField(value = "Height")
    private String height;

    /**
     * 
     */
    @TableField(value = "Weight")
    private String weight;

    /**
     * 
     */
    @TableField(value = "BirthDate")
    private Date birthDate;

    /**
     * 
     */
    @TableField(value = "Nationals")
    private String nationals;

    /**
     * 
     */
    @TableField(value = "Nationality")
    private String nationality;

    /**
     * 
     */
    @TableField(value = "Region")
    private String region;

    /**
     * 
     */
    @TableField(value = "BirthDateAddress")
    private String birthdateAddress;

    /**
     * 
     */
    @TableField(value = "Address")
    private String address;

    /**
     * 
     */
    @TableField(value = "PhoneNumber1")
    private String phoneNumber1;

    /**
     * 
     */
    @TableField(value = "PhoneNumber2")
    private String phoneNumber2;

    /**
     * 
     */
    @TableField(value = "PhoneNumber3")
    private String phoneNumber3;

    /**
     * 
     */
    @TableField(value = "Email")
    private String email;

    /**
     * 
     */
    @TableField(value = "SpecailPhoneNumber")
    private String specailPhoneNumber;

    /**
     * 
     */
    @TableField(value = "FamilyStatus")
    private Boolean familyStatus;

    /**
     * 
     */
    @TableField(value = "CompanyCode")
    private String companyCode;

    /**
     * 
     */
    @TableField(value = "CompanyBranchCode")
    private String companyBranchCode;

    /**
     * 
     */
    @TableField(value = "DepartmentCode")
    private String departmentCode;

    /**
     * 
     */
    @TableField(value = "OfficeCode")
    private String officeCode;

    /**
     * 
     */
    @TableField(value = "PositionCode")
    private Integer positionCode;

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
    @TableField(value = "StatusDelete")
    private Boolean statusDelete;

    /**
     * 
     */
    @TableField(value = "ResignDate")
    private Date resignDate;

    /**
     * 
     */
    @TableField(value = "IsHoldWork")
    private Boolean isHoldWork;

    /**
     * 
     */
    @TableField(value = "IsRetire")
    private Boolean isRetire;

    /**
     * 
     */
    @TableField(value = "RetireDate")
    private Date retiredate;

    /**
     * 
     */
    @TableField(value = "Layer")
    private Integer layer;

    /**
     * 
     */
//    @TableField(value = "EMPID")
//    private String empID;

    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}