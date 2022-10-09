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
public class GordesDistrictVo {

    /**
     * id
     */
    private Integer id;

    /**
     * 城市编码
     */
    private String citycode;

    /**
     * 区域编码
     */
    private String adcode;

    /**
     * 行政区名称
     */
    private String name;

    /**
     * 区域中心点
     */
    private String center;

    /**
     * 行政区划级别
     */
    private String level;

    /**
     * 下级行政区列表
     */
    private String districts;
}
