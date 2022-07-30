package com.run.module.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.Vo.SelectVo;
import com.run.exception.RunException;
import com.run.module.enums.common.WhetherEnum;
import com.run.module.sys.entity.SysMenu;
import com.run.module.sys.entity.SysRoleMenu;
import com.run.module.sys.entity.SysUser;
import com.run.module.sys.entity.VO.AuthVo;
import com.run.module.sys.mapper.SysRoleMenuMapper;
import com.run.module.sys.service.ISysRoleMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 系统角色菜单表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-21
 */
@Service
@Primary
public class SysRoleMenuServiceImpl extends ServiceImpl<SysRoleMenuMapper, SysRoleMenu> implements ISysRoleMenuService {

    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean roleMenuSave(Long roleId, List<Long> menuList) {
        //删除原数据
        LambdaQueryWrapper<SysRoleMenu> lambda = new QueryWrapper<SysRoleMenu>().lambda();
        lambda.eq(SysRoleMenu::getRoleId,roleId);
        this.remove(lambda);
        //保存新数据
        if(CollectionUtils.isNotEmpty(menuList)){
            menuList.forEach(roleMenu ->{
                SysRoleMenu sysRoleMenu = new SysRoleMenu();
                sysRoleMenu.setRoleId(roleId);
                sysRoleMenu.setMenuId(roleMenu);
                this.save(sysRoleMenu);
            });
        }

        return true;
    }

    /**
     * 通过角色ID查询菜单权限
     * @param roleId
     * @return
     */
    @Override
    public List<Long> getRoleMenuList(Long roleId) {
        List<Long> roleMenuList = new ArrayList<>();
        LambdaQueryWrapper<SysRoleMenu> lambda = new QueryWrapper<SysRoleMenu>().lambda();
        lambda.eq(SysRoleMenu::getRoleId,roleId);
        List<SysRoleMenu> roleMenu = this.list(lambda);
        if(CollectionUtils.isNotEmpty(roleMenu)){
            for (SysRoleMenu menu : roleMenu) {
                roleMenuList.add(menu.getMenuId());
            }
        }
        return roleMenuList;
    }

    /**
     * 角色删除 删除数据权限
     * @param roleId
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean deleteRoleMenu(Long roleId) {
        LambdaQueryWrapper<SysRoleMenu> lambda = new QueryWrapper<SysRoleMenu>().lambda();
        lambda.eq(SysRoleMenu::getRoleId,roleId);
        this.remove(lambda);
        return true;
    }

    @Override
    public List<SysMenu> getUserRoleMenu(Long userId,Long parentId) {
        Map<String, Object> menuMap = new HashMap<>();
        menuMap.put("userId",userId);
        menuMap.put("parentId",parentId);
        return this.getBaseMapper().getUserRoleMenu(menuMap);
    }

    /**
     * 通过用户ID查询所对应的菜单权限
     * @param userId
     * @return
     */
    @Override
    public List<AuthVo> getUserRoleMenuAuth(Long userId) {
        return this.getBaseMapper().getUserRoleMenuAuth(userId);
    }

}
