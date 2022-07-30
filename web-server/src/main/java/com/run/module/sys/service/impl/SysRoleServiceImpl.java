package com.run.module.sys.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.exception.RunException;
import com.run.module.sys.entity.BO.RoleBo;
import com.run.module.sys.entity.SysRole;
import com.run.module.sys.mapper.SysRoleMapper;
import com.run.module.sys.service.ISysRoleDataPowerService;
import com.run.module.sys.service.ISysRoleMenuService;
import com.run.module.sys.service.ISysRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 系统角色表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-21
 */
@Service
@Primary
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements ISysRoleService {
    @Autowired
    private ISysRoleMenuService sysRoleMenuService;
    @Autowired
    private ISysRoleDataPowerService roleDataPowerService;

    /**
     * 角色分页查询
     * @param param
     * @return
     */
    @Override
    public IPage<SysRole> page(Map<String, Object> param) {
        LambdaQueryWrapper<SysRole> lambda = new QueryWrapper<SysRole>().lambda();
        IPage<SysRole> page = this.page(new OPage<SysRole>().getPage(param), lambda);
        List<SysRole> records = page.getRecords();
        if(CollectionUtils.isNotEmpty(records)){
            records.forEach(sysRole -> {
                sysRole.setMenuList(sysRoleMenuService.getRoleMenuList(sysRole.getId()));
                sysRole.setDataPowerList(roleDataPowerService.getRoleDataPowerList(sysRole.getId()));
            });
        }
        return page;
    }

    /**
     * 查询所有角色
     * @param param
     * @return
     */
    @Override
    public List<SysRole> allList(Map<String, Object> param) {
        LambdaQueryWrapper<SysRole> lambda = new QueryWrapper<SysRole>().lambda();
        return this.list(lambda);
    }

    /**
     * 创建角色
     * @param roleBo
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysRole create(RoleBo roleBo) {
        //创建实体对象
        SysRole sysRole = new SysRole();
        //复制对象
        BeanUtil.copyProperties(roleBo,sysRole);
        //保存数据
        this.save(sysRole);
        //保存菜单权限数据
        sysRoleMenuService.roleMenuSave(sysRole.getId(), roleBo.getMenuList());
        //保存数据权限数据
        roleDataPowerService.roleDataPowerSave(sysRole.getId(), roleBo.getDataPowerList());
        return sysRole;
    }

    /**
     * 更新角色
     * @param roleBo
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysRole update(RoleBo roleBo) {
        //创建实体对象
        SysRole sysRole = new SysRole();
        //复制对象
        BeanUtil.copyProperties(roleBo,sysRole);
        //更新数据
        this.updateById(sysRole);
        //更新菜单权限数据
        sysRoleMenuService.roleMenuSave(sysRole.getId(), roleBo.getMenuList());
        //保存数据权限数据
        roleDataPowerService.roleDataPowerSave(sysRole.getId(), roleBo.getDataPowerList());
        return null;
    }

    /**
     * 删除角色
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        //通过ID删除数据
        this.removeById(id);
        //删除对应角色权限
        sysRoleMenuService.deleteRoleMenu(id);
        //删除对应数据权限
        roleDataPowerService.deleteDataPower(id);
        return true;
    }
}
