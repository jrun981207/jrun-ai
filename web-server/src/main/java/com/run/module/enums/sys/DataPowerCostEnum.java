package com.run.module.enums.sys;

/**
 * 数据权限条件枚举
 */
public enum DataPowerCostEnum {

    EQ("eq", "等于"),
    NE("ne", "不等于"),
    GT("gt", "大于"),
    GE("ge", "大于等于"),
    LT("lt", "小于"),
    LE("le", "小于等于"),
    BETWEEN("between", "大于等于-小于等于"),
    NOT_BETWEEN("notBetween", "小于等于-大于等于"),
    LIKE("like", "包含"),
    NOT_LIKE("notLike", "不包含"),
    LIKE_LEFT("like_left", "右包含"),
    LIKE_RIGHT("like_right", "左包含"),
    IN("in", "等于(多值)"),
    ONT_IN("not_in", "不等于(多值)");

    private String code;
    private String value;

    DataPowerCostEnum(String code, String value) {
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
