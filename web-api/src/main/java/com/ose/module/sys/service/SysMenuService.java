package com.ose.module.sys.service;

import com.ose.module.sys.bo.SysMenuBo;
import com.ose.module.sys.entity.SysMenu;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ose.module.sys.vo.SysMenuListVo;
import com.ose.module.sys.vo.SysMenuTreeVo;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 系统菜单表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-02-28
 */
public interface SysMenuService extends IService<SysMenu> {
    /**
     * 获取菜单tree列表
     * @param param
     * @return
     */
    List<SysMenuTreeVo> menuTreeList(HashMap<String,Object> param);

    /**
     * 获取菜单tree列表
     * @param param
     * @return
     */
    List<SysMenuListVo> menu(HashMap<String,Object> param);


    /**
     * 菜单保存
     * @param sysMenuBo
     * @return
     */
    SysMenu saveMenu(SysMenuBo sysMenuBo);

    /**
     * 菜单保存
     * @param sysMenuBo
     * @return
     */
    SysMenu updateMenu(SysMenuBo sysMenuBo);
}
