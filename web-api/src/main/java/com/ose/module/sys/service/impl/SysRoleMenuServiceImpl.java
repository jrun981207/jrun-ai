package com.ose.module.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.ose.module.sys.entity.SysRoleMenu;
import com.ose.module.sys.mapper.SysRoleMenuMapper;
import com.ose.module.sys.service.SysRoleMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.concurrent.ConcurrentUtils;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 系统角色菜单表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-02
 */
@Service
@Primary
public class SysRoleMenuServiceImpl extends ServiceImpl<SysRoleMenuMapper, SysRoleMenu> implements SysRoleMenuService {


    @Override
    public void roleMenuSave(String roleId,List<String> list) {
        //删除原数据
        LambdaQueryWrapper<SysRoleMenu> lambda = new QueryWrapper<SysRoleMenu>().lambda();
        lambda.eq(SysRoleMenu::getRoleId,roleId);
        this.remove(lambda);
        //保存新数据
        if(CollectionUtils.isNotEmpty(list)){
            for (String menu : list) {
                SysRoleMenu sysRoleMenu = new SysRoleMenu();
                sysRoleMenu.setMenuId(menu);
                sysRoleMenu.setRoleId(roleId);
                this.save(sysRoleMenu);
            }
        }
    }

    @Override
    public List<String> getRoleMenuList(String roleId) {
        List<String> roleMenuList = new ArrayList<>();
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
}
