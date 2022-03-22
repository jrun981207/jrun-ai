package com.run.module.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.module.sys.entity.SysUserRole;
import com.run.module.sys.mapper.SysUserRoleMapper;
import com.run.module.sys.service.ISysUserRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 系统用户角色 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-22
 */
@Service
@Primary
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole> implements ISysUserRoleService {

    /**
     * 保存用户对应角色
     * @param userId
     * @param roleList
     * @return
     */
    @Override
    public boolean userRoleSave(Long userId, List<Long> roleList) {
        //能先用户ID先删除对应的角色数据
        LambdaQueryWrapper<SysUserRole> queryWrapper = new QueryWrapper<SysUserRole>().lambda();
        queryWrapper.eq(SysUserRole::getUserId,userId);
        this.remove(queryWrapper);
        //保存数据
        if(CollectionUtils.isNotEmpty(roleList)){
            roleList.forEach(roleId ->{
                SysUserRole userRole = new SysUserRole();
                userRole.setUserId(userId);
                userRole.setRoleId(roleId);
                this.save(userRole);
            });
        }
        return true;
    }

    /**
     * 查询用户对应角色
     * @param userId
     * @return
     */
    @Override
    public List<Long> getUserRoleList(Long userId) {
        List<Long> sysUserRoleList = new ArrayList<>();
        LambdaQueryWrapper<SysUserRole> queryWrapper = new QueryWrapper<SysUserRole>().lambda();
        queryWrapper.eq(SysUserRole::getUserId,userId);
        List<SysUserRole> userRoleList = this.list(queryWrapper);
        if(CollectionUtils.isNotEmpty(userRoleList)){
            userRoleList.forEach(userRole ->{
                sysUserRoleList.add(userRole.getRoleId());
            });
        }
        return sysUserRoleList;
    }

    @Override
    public List<String> getUserRoleCode(Long userId) {
        return this.getBaseMapper().getUserRoleCode(userId);
    }
}
