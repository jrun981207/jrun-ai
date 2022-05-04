package com.run.module.enums.base;

public enum PlatformManageTypeEnum {

    ONLINE(1, "线上"),
    OFFLINE(2, "线下");

    private Integer code;
    private String value;

    PlatformManageTypeEnum(Integer code, String value) {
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
