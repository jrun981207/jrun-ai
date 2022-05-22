package com.run.module.plan.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.run.bean.BeanEntity;
import java.util.Date;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 入库
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Getter
@Setter
@TableName("plan_in_depot")
public class PlanInDepot extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 入库单号
     */
    private String inDepotNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 供应商编码
     */
    private String supplierCode;

    /**
     * 供应商名称
     */
    private String supplierName;

    /**
     * 入库时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date inDepotDate;

    /**
     * 备注
     */
    private String remark;

    /**
     * 状态
     */
    private Integer stat;

    /**
     * 入库明细表
     */
    @TableField(exist = false)
    private List<PlanInDepotLine> planInDepotLineList;

}
