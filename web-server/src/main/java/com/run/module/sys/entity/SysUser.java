package com.run.module.sys.entity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import com.run.bean.BeanEntity;
import com.run.module.sys.entity.VO.AuthVo;
import com.run.module.sys.entity.VO.MenuListVo;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import mybatis.mate.annotation.Algorithm;
import mybatis.mate.annotation.FieldEncrypt;

import java.util.List;

/**
 * <p>
 * 用户表 
 * </p>
 *
 * @author Jrun
 * @since 2022-03-10
 */
@Getter
@Setter
@ToString
public class SysUser extends BeanEntity {

    /**
     * 用户编码
     */
    private String userCode;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 密码
     */
    @FieldEncrypt(algorithm = Algorithm.MD5_32)
    private String password;

    /**
     * 用户手机号
     */
    private String mobile;

    /**
     * 性别
     */
    private Integer sex;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 管理员:0-否-NO;1-是-YES;
     */
    private Integer admin;

    /**
     * 失效:0-否-NO;1-是-YES;
     */
    private Integer invalid;


    /**
     * 用户角色权限
     */
    @TableField(exist = false)
    private List<Long> roleList;

    /**
     * 用户菜单
     */
    @TableField(exist = false)
    private List<MenuListVo> menuList;

    /**
     * 用户权限标识符号
     */
    @TableField(exist = false)
    private List<AuthVo> permissions;
}
