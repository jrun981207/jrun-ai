package com.run.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 打印模板
 * </p>
 *
 * @author Jrun
 * @since 2022-08-20
 */
@Getter
@Setter
@TableName("sys_print_template")
public class SysPrintTemplate extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 菜单名
     */
    private String menuName;

    /**
     * 模板名称
     */
    private String templateName;

    /**
     * 模板JSON
     */
    private String templateJson;

    /**
     * 备注
     */
    private String remark;


}
