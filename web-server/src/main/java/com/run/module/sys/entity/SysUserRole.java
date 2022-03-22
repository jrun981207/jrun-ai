package com.run.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * <p>
 * 系统用户角色
 * </p>
 *
 * @author Jrun
 * @since 2022-03-22
 */
@Getter
@Setter
@TableName("sys_user_role")
public class SysUserRole extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 角色ID
     */
    private Long roleId;

}
