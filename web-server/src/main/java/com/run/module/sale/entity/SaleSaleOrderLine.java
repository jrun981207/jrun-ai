package com.run.module.sale.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * <p>
 * 销售订单明细
 * </p>
 *
 * @author Jrun
 * @since 2022-05-06
 */
@Getter
@Setter
@TableName("sale_sale_order_line")
public class SaleSaleOrderLine extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 销售订单ID
     */
    private Long saleOrderId;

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
     * 退货数量
     */
    private BigDecimal retreatNum;

    /**
     * 订单明细类型
     */
    private Integer orderLineType;


}
