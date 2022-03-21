package com.run.module.sys.entity.VO;

import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;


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
public class SysMenuTreeVo extends BeanEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 下拉选择key
     */
    private Long key;

    /**
     * 下拉选择label
     */
    private String label;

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
    private Long disabled;

    /**
     * 隐藏菜单:0-否-NO;1-是-YES;
     */
    private Long hidden;

    /**
     * 缓存路由:0-否-NO;1-是-YES;
     */
    private Long keepAlive;

    /**
     * 类型:1-目录-CATALOGUE;2-菜单-MENU;3-按钮-BUTTON;
     */
    private Long type;

    /**
     * 权限
     */
    private String auth;

    /**
     * 失效:0-否-NO;1-是-YES;
     */
    private Long invalid;


    /**
     * 上级ID
     */
    private Long parentId;

    /**
     * 上级名称
     */
    private  String parentName;

    /**
     * 下线菜单集合
     */
    private List<SysMenuTreeVo> children;
}
