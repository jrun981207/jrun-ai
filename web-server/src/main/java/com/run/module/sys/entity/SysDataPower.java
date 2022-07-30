package com.run.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * <p>
 * 数据权限表
 * </p>
 *
 * @author Jrun
 * @since 2022-06-09
 */
@Getter
@Setter
@TableName("sys_data_power")
public class SysDataPower extends BeanEntity {

    /**
     * 租户ID
     */
    private Long tenantId;

    /**
     * 表名
     */
    private String tableName;

    /**
     * 表说明
     */
    private String tableExplain;

    /**
     * 规则
     */
    private String rule;

    /**
     * 数据权限明细表
     */
    @TableField(exist = false)
    private List<SysDataPowerLine> dataPowerLineList;


}
