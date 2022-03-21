package com.run.module.sys.service;

import com.run.module.sys.entity.SysMenu;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.sys.entity.VO.SysMenuTreeVo;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 系统菜单表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-13
 */
public interface ISysMenuService extends IService<SysMenu> {
    /**
     * 查询所有数据
     * @return
     */
    List<SysMenuTreeVo> allTreeList(Map<String,Object> map);

    /**
     * 添加菜单
     * @param sysMenu
     * @return
     */
    SysMenu create (SysMenu sysMenu);

    /**
     * 更新菜单
     * @param sysMenu
     * @return
     */
    SysMenu modify (SysMenu sysMenu);

    void delete(Long id);
}
