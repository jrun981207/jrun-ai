package com.run.module.sys.entity.BO;

import com.run.bean.BeanEntity;
import lombok.Data;

import java.util.List;

@Data
public class RoleBo extends BeanEntity {

    private static final long serialVersionUID = 1L;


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
    private Integer roleType;

    /**
     * 菜单权限
     */
    private List<Long> menuList;

    /**
     * 数据权限
     */
    private List<Long> dataPowerList;
}
