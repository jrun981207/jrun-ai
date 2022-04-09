package com.run.module.sys.entity.VO;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class MenuListVo {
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
    private MenuMetaVo meta;

    /**
     * 下级菜单
     */
    private List<MenuListVo> children;
}
