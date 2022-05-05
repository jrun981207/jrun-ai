package com.run.module.enums.common;

public enum StatEnum {

    ONE(1, "制单"),
    /*    TWO(2, "已启动"),
        THREE(3, "待审核"),*/
    FIVE(5, "已审核");

    private Integer code;
    private String value;

    StatEnum(Integer code, String value) {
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
