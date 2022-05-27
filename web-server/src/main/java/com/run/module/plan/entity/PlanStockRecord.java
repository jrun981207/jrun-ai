package com.run.module.plan.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * <p>
 * 库存记录
 * </p>
 *
 * @author Jrun
 * @since 2022-05-05
 */
@Getter
@Setter
@TableName("plan_stock_record")
public class PlanStockRecord extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 库存ID
     */
    private Long planStockId;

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
     * 库存量
     */
    private BigDecimal stockNum;

    /**
     * 总成本
     */
    private BigDecimal finalCost;

    /**
     * 成本价
     */
    private BigDecimal costPrice;

    /**
     * 订单号
     */
    private String orderNo;

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 订单明细ID
     */
    private Long orderLineId;


}
