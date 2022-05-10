package com.run.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * <p>
 * 单号表
 * </p>
 *
 * @author Jrun
 * @since 2022-05-08
 */
@Getter
@Setter
@TableName("sys_bill_no")
public class SysBillNo extends BeanEntity {

    /**
     * 租户ID
     */
    private Long tenantId;

    /**
     * 表名
     */
    private String tableName;

    /**
     * 表说明
     */
    private String tableExplain;

    /**
     * 前缀
     */
    private String prefix;

    /**
     * 序列长度
     */
    private Long serialLength;

    /**
     * 下一个长度
     */
    private BigDecimal enxtNumber;

    /**
     * 现在日期
     */
    private String nowDate;


}
