package com.run.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * <p>
 * 系统角色表
 * </p>
 *
 * @author Jrun
 * @since 2022-03-21
 */
@Getter
@Setter
@TableName("sys_role")
public class SysRole extends BeanEntity {

    /**
     * 租户ID
     */
    private Long tenantId;

    /**
     * 角色编码
     */
    private String roleCode;

    /**
     * 角色名称
     */
    private String roleName;

    /**
     * 角色类型
     */
    private Long roleType;

    /**
     * 角色菜单权限
     */
    @TableField(exist = false)
    private List<Long> menuList;

    /**
     * 角色数据权限
     */
    @TableField(exist = false)
    private List<Long> dataPowerList;


}
