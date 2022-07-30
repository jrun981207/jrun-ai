package com.run.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 数据权限明细表
 * </p>
 *
 * @author Jrun
 * @since 2022-06-09
 */
@Getter
@Setter
@TableName("sys_data_power_line")
public class SysDataPowerLine extends BeanEntity {

    /**
     * 租户ID
     */
    private Long tenantId;

    /**
     * 数据权限ID
     */
    private Long dataPowerId;

    /**
     * 逻辑
     */
    private String logic;

    /**
     * 字段名
     */
    private String columnName;

    /**
     * 条件
     */
    private String cost;

    /**
     * 值
     */
    private String value;

    /**
     * 备注
     */
    private String remark;


}
