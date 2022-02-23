package com.ose.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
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
    @TableField("MOBILE")
    private Integer mobile;

    /**
     * 性别
     */
    @TableField("SEX")
    private Integer sex;

    /**
     * 头像
     */
    @TableField("AVATAR")
    private String avatar;

    /**
     * 邮箱
     */
    @TableField("EMAIL")
    private String email;

    /**
     * 邮箱
     */
    @TableField("STATUS")
    private Integer status;

    /**
     * 创建人
     */
    @TableField("CREATE_BY")
    private String createBy;

    /**
     * 创建时间
     */
    @TableField("CREATE_DATE")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createDate;

    /**
     * 更新人
     */
    @TableField("UPDATE_BY")
    private String updateBy;

    /**
     * 更新时间
     */
    @TableField("UPDATE_DATE")
    private LocalDateTime updateDate;


}
