package com.run.module.sys.entity.VO;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * 权限VO
 */
@Getter
@Setter
@ToString
public class GordesStatusVo {

    /**
     * 状态
     */
    private Integer status;

    /**
     * 说明
     */
    private String info;

    /**
     * 状态码
     */
    private String infocode;

    /**
     * 行政区列表
     */
    private String districts;
}
