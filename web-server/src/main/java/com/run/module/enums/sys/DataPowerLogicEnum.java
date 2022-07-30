package com.run.module.enums.sys;

/**
 * 数据权限逻辑枚举
 */
public enum DataPowerLogicEnum {

    AND("and", "并且"),
    OR("or", "或者");

    private String code;
    private String value;

    DataPowerLogicEnum(String code, String value) {
        this.code = code;
        this.value = value;
    }

    public String getCode() {
        return code;
    }

    public String getValue() {
        return value;
    }
}
