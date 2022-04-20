package com.run.Vo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class TableAttributeVo {

    /**
     * 字段
     */
    private String columnName;

    /**
     * 字段类型
     */
    private String columnType;

    /**
     * 字段说明
     */
    private String columnComment;
}
