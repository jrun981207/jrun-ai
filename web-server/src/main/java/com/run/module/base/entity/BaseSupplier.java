package com.run.module.base.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 供应商
 * </p>
 *
 * @author Jrun
 * @since 2022-05-19
 */
@Getter
@Setter
@TableName("base_supplier")
public class BaseSupplier extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 供应商编码
     */
    private String supplierCode;

    /**
     * 供应商名称
     */
    private String supplierName;

    /**
     * 供应商类型
     */
    private Integer supplierType;

    /**
     * 是否自有
     */
    private Integer isSelf;

    /**
     * 备注
     */
    private String remark;

    /**
     * 失效
     */
    private Integer invaild;


}
