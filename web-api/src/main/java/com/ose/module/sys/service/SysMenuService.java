package com.ose.module.sys.service;

import com.ose.module.sys.entity.SysMenu;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ose.module.sys.vo.SysMenuVo;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 系统菜单表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-02-23
 */
public interface SysMenuService extends IService<SysMenu> {

    /**
     * 获取tree菜单列表
     * @param param
     * @return
     */
    List<SysMenuVo> menuList(HashMap<String,Object> param);

    /**
     * 菜单保存
     * @param menu
     * @return
     */
    SysMenu menuSave(SysMenu menu);

    /**
     * 菜单修改
     * @param menu
     * @return
     */
    SysMenu menuUpdate(SysMenu menu);
}
