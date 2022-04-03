package com.run.Vo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 用户下拉选择VO
 */
@Getter
@Setter
@ToString
public class SelectVo {

    /**
     * 值
     */
    private Long value;

    /**
     * 名称
     */
    private String label;
}
