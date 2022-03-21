package com.run.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 系统角色菜单表
 * </p>
 *
 * @author Jrun
 * @since 2022-03-21
 */
@Getter
@Setter
@TableName("sys_role_menu")
public class SysRoleMenu extends BeanEntity {

    /**
     * 租户ID
     */
    private Long tenantId;

    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 菜单ID
     */
    private Long menuId;


}
