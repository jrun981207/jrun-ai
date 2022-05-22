package com.run.module.plan.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * <p>
 * 入库明细
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Getter
@Setter
@TableName("plan_in_depot_line")
public class PlanInDepotLine extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 入库ID
     */
    private Long inDepotId;

    /**
     * 产品ID
     */
    private Long productId;

    /**
     * 产品规格
     */
    private String productCode;

    /**
     * 产品名称
     */
    private String productName;

    /**
     * 单位
     */
    private String unit;

    /**
     * 规格
     */
    private String specs;

    /**
     * 数量
     */
    private BigDecimal inDepotNum;


    /**
     * 成本
     */
    private BigDecimal finalCost;


    /**
     * 成本价
     */
    private BigDecimal costPrice;


}
