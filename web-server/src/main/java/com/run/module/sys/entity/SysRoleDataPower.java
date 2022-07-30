package com.run.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 系统角色数据权限表
 * </p>
 *
 * @author Jrun
 * @since 2022-06-17
 */
@Getter
@Setter
@TableName("sys_role_data_power")
public class SysRoleDataPower extends BeanEntity {

    /**
     * 租户ID
     */
    private Long tenantId;

    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 数据权限ID
     */
    private Long dataPowerId;


}
