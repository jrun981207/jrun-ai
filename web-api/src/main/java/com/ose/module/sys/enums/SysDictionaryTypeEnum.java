package com.ose.module.sys.enums;

public enum SysDictionaryTypeEnum {

    DICTIONARY(1, "字典"),
    DICTIONARY_TYPE(2, "字典项目");

    private Integer code;
    private String value;

    SysDictionaryTypeEnum(Integer code, String value) {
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
