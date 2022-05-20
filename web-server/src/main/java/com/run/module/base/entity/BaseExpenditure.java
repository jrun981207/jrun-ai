package com.run.module.base.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.run.bean.BeanEntity;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 支出
 * </p>
 *
 * @author Jrun
 * @since 2022-05-20
 */
@Getter
@Setter
@TableName("base_expenditure")
public class BaseExpenditure extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 支出单号
     */
    private String expenditureNo;

    /**
     * 支出日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date expenditureDate;

    /**
     * 生活伙食(元)
     */
    private BigDecimal foodAmount;

    /**
     * 应酬(元)
     */
    private BigDecimal replyAmount;

    /**
     * 办公(元)
     */
    private BigDecimal workAmount;

    /**
     * 食材(元)
     */
    private BigDecimal ingredientsAmount;

    /**
     * 原料(元)
     */
    private BigDecimal materialAmount;

    /**
     * 成品(元)
     */
    private BigDecimal finishedAmount;

    /**
     * 车辆(元)
     */
    private BigDecimal carsAmount;

    /**
     * 人工(元)
     */
    private BigDecimal labourAmount;

    /**
     * 通讯(元)
     */
    private BigDecimal signalAmount;

    /**
     * 运费(元)
     */
    private BigDecimal freightAmount;

    /**
     * 房租水电(元)
     */
    private BigDecimal rentAmount;

    /**
     * 其他支出(元)
     */
    private BigDecimal otherAmount;

    /**
     * 备注
     */
    private String remark;


}
