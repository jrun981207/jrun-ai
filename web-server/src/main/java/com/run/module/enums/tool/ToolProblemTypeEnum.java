package com.run.module.enums.tool;

public enum ToolProblemTypeEnum {

    DEMAND(1, "需求"),
    PROBLEM(2, "问题");
    private Integer code;
    private String value;

    ToolProblemTypeEnum(Integer code, String value) {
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
