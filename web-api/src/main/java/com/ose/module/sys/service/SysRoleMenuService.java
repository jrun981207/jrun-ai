package com.ose.module.sys.service;

import com.ose.module.sys.entity.SysRoleMenu;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 系统角色菜单表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-02
 */
public interface SysRoleMenuService extends IService<SysRoleMenu> {

     void  roleMenuSave(String roleId ,List<String> list);

     List<String> getRoleMenuList(String roleId);

}
