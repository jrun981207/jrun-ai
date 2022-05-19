package com.run.module.sale.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.run.bean.BeanEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.run.module.plan.entity.PlanInDepotLine;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 销售订单
 * </p>
 *
 * @author Jrun
 * @since 2022-05-06
 */
@Getter
@Setter
@TableName("sale_sale_order")
public class SaleSaleOrder extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 销售订单号
     */
    private String saleOrderNo;

    /**
     * 销售日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date saleOrderDate;

    /**
     * 平台ID
     */
    private Long platformId;

    /**
     * 平台名称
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
     * 销售金额
     */
    private BigDecimal saleOrderAmount;

    /**
     * 运费
     */
    private BigDecimal freightAmount;

    /**
     * 状态
     */
    private Integer stat;

    /**
     * 销售订单明细表
     */
    @TableField(exist = false)
    private List<SaleSaleOrderLine> saleOrderLineList;

}
