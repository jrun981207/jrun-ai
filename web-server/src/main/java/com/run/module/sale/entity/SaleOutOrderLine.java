package com.run.module.sale.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * <p>
 * 出库单明细
 * </p>
 *
 * @author Jrun
 * @since 2022-05-09
 */
@Getter
@Setter
@TableName("sale_out_order_line")
public class SaleOutOrderLine extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 出库单ID
     */
    private Long outOrderId;

    /**
     * 销售单明细ID
     */
    private Long saleOrderLineId;

    /**
     * 产品ID
     */
    private Long productId;

    /**
     * 产品编码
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
    private BigDecimal saleOrderNum;

    /**
     * 库存ID
     */
    private Long planStockId;

    /**
     * 成本价
     */
    private BigDecimal costPrice;

    /**
     * 总成本
     */
    private BigDecimal finalCost;

    /**
     * 类型
     */
    private Integer orderLineType;


}
