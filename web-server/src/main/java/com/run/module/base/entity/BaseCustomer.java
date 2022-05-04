package com.run.module.base.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 客户
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Getter
@Setter
@TableName("base_customer")
public class BaseCustomer extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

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
    private Long mobile;

    /**
     * 地址
     */
    private String address;

    /**
     * 备注
     */
    private String remark;

    /**
     * 失效
     */
    private Long invaild;


}
