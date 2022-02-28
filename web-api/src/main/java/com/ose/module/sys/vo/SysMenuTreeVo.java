package com.ose.module.sys.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class SysMenuTreeVo {
    /**
     * 主键ID
     */
    private String id;

    /**
     * tree键值
     */
    private String key;

    /**
     * tree名称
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
    private Integer sort;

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
    private String auto;

    /**
     * 上级ID
     */
    private String parentId;

    /**
     * 上级名称
     */
    private String parentName;

    /**
     * 创建人ID
     */
    private String createId;

    /**
     * 创建人姓名
     */
    private String createBy;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createDate;

    /**
     * 修改人ID
     */
    private String updateId;

    /**
     * 修改人
     */
    private String updateBy;

    /**
     * 修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateDate;

    /**
     * 下级菜单
     */
    private List<SysMenuTreeVo> children;
}
