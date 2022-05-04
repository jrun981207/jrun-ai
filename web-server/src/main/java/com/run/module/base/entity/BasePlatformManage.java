package com.run.module.base.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 平台管理
 * </p>
 *
 * @author Jrun
 * @since 2022-05-02
 */
@Getter
@Setter
@TableName("base_platform_manage")
public class BasePlatformManage extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 平台
     */
    private String platform;

    /**
     * 账号
     */
    private String platformAccount;

    /**
     * 名称
     */
    private String platformName;

    /**
     * 手机号
     */
    private Long mobile;

    /**
     * 失效:0、否 1、是
     */
    private Integer invaild;

    /**
     * 类型:1、线上；2、线下
     */
    private Integer platformType;


}
