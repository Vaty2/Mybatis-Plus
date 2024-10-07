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
 * @TableName SHtbUserSystem
 */
@TableName(value ="SHtbUserSystem")
@Data
public class Shtbusersystem implements Serializable {
    /**
     * 
     */
    @TableField(value = "ID")
    private Long id;

    /**
     * 
     */
    @TableField(value = "UserCode")
    private String usercode;

    /**
     * 
     */
    @TableField(value = "FirstName")
    private String firstname;

    /**
     * 
     */
    @TableField(value = "LastName")
    private String lastname;

    /**
     * 
     */
    @TableField(value = "UserName")
    private String username;

    /**
     * 
     */
    @TableField(value = "Password")
    private String password;

    /**
     * 
     */
    @TableField(value = "CardID")
    private String cardid;

    /**
     * 
     */
    @TableField(value = "Phone")
    private String phone;

    /**
     * 
     */
    @TableField(value = "Email")
    private String email;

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

    /**
     * 
     */
    @TableField(value = "IsInUsed")
    private Boolean isinused;

    /**
     * 
     */
    @TableField(value = "LastLogin")
    private Date lastlogin;

    /**
     * 
     */
    @TableField(value = "NumOfFail")
    private Integer numoffail;

    /**
     * 
     */
    @TableField(value = "RecordIsLock")
    private Integer recordislock;

    /**
     * 
     */
    @TableField(value = "IsDeleted")
    private Boolean isdeleted;

    /**
     * 
     */
    @TableField(value = "Picture")
    private String picture;

    /**
     * 
     */
    @TableField(value = "StaffCode")
    private String staffcode;

    /**
     *
     */
    @TableField(value = "Status")
    private Long status;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}