package com.run.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 行政区域
 * </p>
 *
 * @author Jrun
 * @since 2022-10-09
 */
@Getter
@Setter
@TableName("sys_area")
public class SysArea extends BeanEntity {

    /**
     * 组织ID
     */
    private Integer tenantId;

    /**
     * 城市编码
     */
    private String cityCode;

    /**
     * 区域编码
     */
    private String adCode;

    /**
     * 父级ID
     */
    private Long parentId;

    /**
     * 行政区域名称
     */
    private String name;

    /**
     * 行政区边界坐标点
     */
    private String polyLine;

    /**
     * 区域中心点
     */
    private String center;

    /**
     * 行政区域级别
     */
    private String level;

    /**
     * 备注
     */
    private String remark;


}
