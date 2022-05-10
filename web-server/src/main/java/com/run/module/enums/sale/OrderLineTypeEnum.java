package com.run.module.enums.sale;

public enum OrderLineTypeEnum {

    NORMAL(1, "正常"),
    REISSUE(2, "补发");

    private Integer code;
    private String value;

    OrderLineTypeEnum(Integer code, String value) {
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
