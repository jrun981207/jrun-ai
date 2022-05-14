package com.run.module.sale.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.run.bean.BeanEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 退货订单
 * </p>
 *
 * @author Jrun
 * @since 2022-05-14
 */
@Getter
@Setter
@TableName("sale_retreat_order")
public class SaleRetreatOrder extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 退货订单
     */
    private String retreatOrderNo;

    /**
     * 退货日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date retreatOrderDate;

    /**
     * 销售订单ID
     */
    private Long saleOrderId;

    /**
     * 销售订单号
     */
    private String saleOrderNo;

    /**
     * 销售日期
     */
    private Date saleOrderDate;

    /**
     * 平台ID
     */
    private Long platformId;

    /**
     * 平台
     */
    private String platform;

    /**
     * 客户ID
     */
    private Long customerId;

    /**
     * 客户编码
     */
    private String customerCode;

    /**
     * 客户名称
     */
    private String customerName;

    /**
     * 手机号
     */
    private Long customerMobile;

    /**
     * 地址
     */
    private String customerAddress;

    /**
     * 退货金额
     */
    private BigDecimal retreatOrderAmount;

    /**
     * 运费
     */
    private BigDecimal freightAmount;

    /**
     * 状态
     */
    private Integer stat;

    /**
     * 退货订单明细表
     */
    @TableField(exist = false)
    private List<SaleRetreatOrderLine> retreatOrderLineList;



}
