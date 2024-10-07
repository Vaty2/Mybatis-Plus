package com.ppap.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName SHtbGroupDetail
 */
@TableName(value ="SHtbGroupDetail")
@Data
public class Shtbgroupdetail implements Serializable {
    /**
     * 
     */
//    @TableField(value = "ID")
    private Long id;

    /**
     * 
     */
    @TableField(value = "GroupCode")
    private String groupcode;

    /**
     * 
     */
    @TableField(value = "FunctionCode")
    private String functioncode;

    /**
     * 
     */
    @TableField(value = "Description")
    private String description;

    /**
     * 
     */
    @TableField(value = "ControlString")
    private String controlstring;

    /**
     * 
     */
    @TableField(value = "aView")
    private Boolean aview;

    /**
     * 
     */
    @TableField(value = "aNew")
    private Boolean anew;

    /**
     * 
     */
    @TableField(value = "aCopy")
    private Boolean acopy;

    /**
     * 
     */
    @TableField(value = "aDelete")
    private Boolean adelete;

    /**
     * 
     */
    @TableField(value = "aInactive")
    private Boolean ainactive;

    /**
     * 
     */
    @TableField(value = "aActive")
    private Boolean aactive;

    /**
     * 
     */
    @TableField(value = "aEdit")
    private Boolean aedit;

    /**
     * 
     */
    @TableField(value = "aPrint")
    private Boolean aprint;

    /**
     * 
     */
    @TableField(value = "aExport")
    private Boolean aexport;

    /**
     * 
     */
    @TableField(value = "Status")
    private String status;

    /**
     * 
     */
    @TableField(value = "IsDeleted")
    private Boolean isdeleted;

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