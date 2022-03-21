package com.run.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;


/**
 * <p>
 * 系统菜单表
 * </p>
 *
 * @author Jrun
 * @since 2022-03-13
 */
@Getter
@Setter
@ToString
@TableName("sys_menu")
public class SysMenu extends BeanEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 路径
     */
    private String path;

    /**
     * 名称
     */
    private String name;

    /**
     * 组件
     */
    private String component;

    /**
     * 重定向
     */
    private String redirect;

    /**
     * 图标
     */
    private String icon;

    /**
     * 标题
     */
    private String title;

    /**
     * 排序
     */
    private Long sort;

    /**
     * 禁用菜单:0-否-NO;1-是-YES;
     */
    private Integer disabled;

    /**
     * 隐藏菜单:0-否-NO;1-是-YES;
     */
    private Integer hidden;

    /**
     * 缓存路由:0-否-NO;1-是-YES;
     */
    private Integer keepAlive;

    /**
     * 类型:1-目录-CATALOGUE;2-菜单-MENU;3-按钮-BUTTON;
     */
    private Integer type;

    /**
     * 权限
     */
    private String auth;

    /**
     * 失效:0-否-NO;1-是-YES;
     */
    private Integer invalid;


    /**
     * 上级ID
     */
    private Long parentId;

    /**
     * 上级名称
     */
    private String parentName;

}
