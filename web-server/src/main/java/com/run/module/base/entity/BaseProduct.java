package com.run.module.base.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 产品
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Getter
@Setter
@TableName("base_product")
public class BaseProduct extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 产品规格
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
     * 备注
     */
    private String remark;

    /**
     * 失效
     */
    private Integer invaild;


}
