package com.run.module.sale.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.run.bean.BeanEntity;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 补单
 * </p>
 *
 * @author Jrun
 * @since 2022-05-10
 */
@Getter
@Setter
@TableName("sale_repair_order")
public class SaleRepairOrder extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 补单号
     */
    private String saleRepairNo;

    /**
     * 补单日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date saleRepairDate;

    /**
     * 平台ID
     */
    private Long platformId;

    /**
     * 平台
     */
    private String platform;

    /**
     * 销售金额
     */
    private Double saleRepairAmount;

    /**
     * 备注
     */
    private String remark;

    /**
     * 状态
     */
    private Long stat;


}
