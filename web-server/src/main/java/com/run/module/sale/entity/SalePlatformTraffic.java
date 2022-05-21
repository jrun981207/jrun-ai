package com.run.module.sale.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.run.bean.BeanEntity;
import java.util.Date;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 平台流量
 * </p>
 *
 * @author Jrun
 * @since 2022-05-12
 */
@Getter
@Setter
@TableName("sale_platform_traffic")
public class SalePlatformTraffic extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 单号
     */
    private String platformTrafficNo;

    /**
     * 日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date platformTrafficDate;

    /**
     * 平台ID
     */
    private Long platformId;

    /**
     * 平台
     */
    private String platformName;

    /**
     * 流量
     */
    private Integer traffic;

    /**
     * 访客
     */
    private Integer visitor;

    /**
     * 点击
     */
    private Integer click;

    /**
     * 备注
     */
    private String remark;

    /**
     * 状态
     */
    private Long stat;


}
