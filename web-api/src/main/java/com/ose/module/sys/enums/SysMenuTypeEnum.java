package com.ose.module.sys.enums;

public enum SysMenuTypeEnum {

    CATALOGUE(1, "顶级菜单"),
    MENU(2, "子级菜单"),
    BUTTON(3, "菜单按钮");

    private Integer code;
    private String value;

    SysMenuTypeEnum(Integer code, String value) {
        this.code = code;
        this.value = value;
    }

    public Integer getCode() {
        return code;
    }

    public String getValue() {
        return value;
    }
}
