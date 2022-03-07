package com.ose.module.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.ose.module.sys.entity.SysUserRole;
import com.ose.module.sys.mapper.SysUserRoleMapper;
import com.ose.module.sys.service.SysUserRoleService;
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
 * @since 2022-03-05
 */
@Service
@Primary
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole> implements SysUserRoleService {

    /**
     * 保存用户角色数据
     * @param userId
     * @param roleList
     */
    @Override
    public void userRoleSave(String userId, List<String> roleList) {
        //能先用户ID先删除对应的角色数据
        LambdaQueryWrapper<SysUserRole> queryWrapper = new QueryWrapper<SysUserRole>().lambda();
        queryWrapper.eq(SysUserRole::getUserId,userId);
        this.remove(queryWrapper);
        //保存数据
        if(CollectionUtils.isNotEmpty(roleList)){
            for (String roleId : roleList) {
                SysUserRole userRole = new SysUserRole();
                userRole.setUserId(userId);
                userRole.setRoleId(roleId);
                this.save(userRole);
            }
        }
    }

    /**
     * 通过用户ID获取用户角色数据
     * @param userId
     * @return
     */
    @Override
    public List<String> getUserRoleList(String userId) {
        List<String> sysUserRoleList = new ArrayList<>();
        LambdaQueryWrapper<SysUserRole> queryWrapper = new QueryWrapper<SysUserRole>().lambda();
        queryWrapper.eq(SysUserRole::getUserId,userId);
        List<SysUserRole> userRoleList = this.list(queryWrapper);
        if(CollectionUtils.isNotEmpty(userRoleList)){
            for (SysUserRole sysUserRole : userRoleList) {
                sysUserRoleList.add(sysUserRole.getRoleId());
            }
        }
        return sysUserRoleList;
    }
}
