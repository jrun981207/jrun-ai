package com.run.module.sale.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.run.bean.BeanEntity;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 微信流量
 * </p>
 *
 * @author Jrun
 * @since 2022-05-19
 */
@Getter
@Setter
@TableName("sale_chat_traffic")
public class SaleChatTraffic extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 单号
     */
    private String chatTrafficNo;

    /**
     * 日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date chatTrafficDate;

    /**
     * 平台ID
     */
    private Long platformId;

    /**
     * 平台
     */
    private String platformName;

    /**
     * 加人数
     */
    private BigDecimal addPeopleNum;

    /**
     * 总人数
     */
    private BigDecimal totalPeopleNum;

    /**
     * 备注
     */
    private String remark;

    /**
     * 状态
     */
    private Integer stat;


}
