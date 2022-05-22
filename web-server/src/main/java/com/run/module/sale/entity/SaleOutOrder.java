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
 * 出库单
 * </p>
 *
 * @author Jrun
 * @since 2022-05-09
 */
@Getter
@Setter
@TableName("sale_out_order")
public class SaleOutOrder extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 出库单号
     */
    private String outOrderNo;

    /**
     * 出库日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date outOrderDate;

    /**
     * 销售订单ID
     */
    private Long saleOrderId;

    /**
     * 销售订单号
     */
    private String saleOrderNo;

    /**
     * 平台ID
     */
    private Long platformId;

    /**
     * 平台
     */
    private String platformName;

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
     * 重量（KG）
     */
    private BigDecimal logisticsWeight;

    /**
     * 运费
     */
    private BigDecimal freightAmount;

    /**
     * 运单号
     */
    private Long awbNo;

    /**
     * 状态
     */
    private Integer stat;

    /**
     * 出库订单明细表
     */
    @TableField(exist = false)
    private List<SaleOutOrderLine> saleOutOrderLineList;

}
