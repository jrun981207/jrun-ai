package com.run.module.sale.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 退货订单明细
 * </p>
 *
 * @author Jrun
 * @since 2022-05-14
 */
@Getter
@Setter
@TableName("sale_retreat_order_line")
public class SaleRetreatOrderLine extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 退货订单ID
     */
    private Long retreatId;

    /**
     * 销售订单明细ID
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
    private Long retreatNum;

    /**
     * 类型
     */
    private Long orderLineType;


}
