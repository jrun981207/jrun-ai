package com.run.module.sys.service;

import com.run.Vo.SelectVo;
import com.run.module.sys.entity.SysMenu;
import com.run.module.sys.entity.SysRoleMenu;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.sys.entity.SysUser;
import com.run.module.sys.entity.VO.AuthVo;

import java.util.List;

/**
 * <p>
 * 系统角色菜单表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-21
 */
public interface ISysRoleMenuService extends IService<SysRoleMenu> {

    /**
     * 角色菜单权限保存
     *
     * @param id
     * @param menuList
     * @return
     */
    boolean roleMenuSave(Long id, List<Long> menuList);

    /**
     * 查询对应角色菜单权限
     * @param roleId
     * @return
     */
    List<Long> getRoleMenuList(Long roleId);

    /**
     * 删除角色对应的菜单权限
     * @param roleId
     * @return
     */
    boolean deleteRoleMenu(Long roleId);

    /**
     * 通过用户ID查询用户对拥有的菜单
     * @param userId
     * @return
     */
    List<SysMenu> getUserRoleMenu(Long userId,Long parentId);

    /**
     * 通过用户ID查询用户对拥有的菜单权限
     * @param userId
     * @return
     */
    List<AuthVo> getUserRoleMenuAuth(Long userId);

}
