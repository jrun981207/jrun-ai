package com.run.module.enums.tool;

public enum ToolProblemTyeEnum {

    WAIT(1, "等待处理"),
    PROCESSING(2, "处理中"),
    SOLVED(3, "已解决"),
    REWORK(4, "返工");
    private Integer code;
    private String value;

    ToolProblemTyeEnum(Integer code, String value) {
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
