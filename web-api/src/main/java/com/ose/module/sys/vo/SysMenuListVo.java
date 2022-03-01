package com.ose.module.sys.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class SysMenuListVo {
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
     * meta
     */
    private SysMenuMetaVo meta;

    /**
     * 下级菜单
     */
    private List<SysMenuListVo> children;
}
