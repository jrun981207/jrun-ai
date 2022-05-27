package com.run.module.plan.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.run.bean.BeanEntity;

import java.math.BigDecimal;
import java.util.Date;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 库存
 * </p>
 *
 * @author Jrun
 * @since 2022-05-05
 */
@Getter
@Setter
@TableName("plan_stock")
public class PlanStock extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 产品ID
     */
    private Long productId;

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
     * 总库存
     */
    private BigDecimal totalStockNum;

    /**
     * 库存量
     */
    private BigDecimal stockNum;

    /**
     * 可用库存量
     */
    private BigDecimal usableStockNum;

    /**
     * 总成本
     */
    private BigDecimal finalCost;

    /**
     * 成本价
     */
    private BigDecimal costPrice;

    /**
     * 添加时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date addDate;


}
