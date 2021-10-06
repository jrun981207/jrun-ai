package com.ose.module.sys.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * <p>
 * 用户表 
 * </p>
 *
 * @author astupidcoder
 * @since 2021-10-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SystemUser extends Model {

    private static final long serialVersionUID = 1L;

    /**
     * 乐观锁
     */
    @TableField("REVISION")
    private Integer revision;

    /**
     * 主键ID
     */
    @TableId("ID")
    private String id;

    /**
     * 组织ID
     */
    @TableField("TISSUE")
    private Integer tissue;

    /**
     * 用户编码
     */
    @TableField("USER_CODE")
    private String userCode;

    /**
     * 用户名称
     */
    @TableField("USER_NAME")
    private String userName;

    /**
     * 密码
     */
    @TableField("PASSWORD")
    private String password;

    /**
     * 用户手机号
     */
    @TableField("USER_TELEPHONE")
    private Integer userTelephone;

    /**
     * 性别
     */
    @TableField("SEX")
    private Integer sex;

    /**
     * 创建人
     */
    @TableField("CREATED_BY")
    private String createdBy;

    /**
     * 创建时间
     */
    @TableField("CREATED_TIME")
    private LocalDateTime createdTime;

    /**
     * 更新人
     */
    @TableField("UPDATED_BY")
    private String updatedBy;

    /**
     * 更新时间
     */
    @TableField("UPDATED_TIME")
    private LocalDateTime updatedTime;


}
