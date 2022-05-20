package com.run.module.enums.base;

public enum SupplierTypeEnum {

    PRODUCT(1, "产品"),
    PACKING(2, "包装");

    private Integer code;
    private String value;

    SupplierTypeEnum(Integer code, String value) {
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
