package com.run.module.sys.service;

import com.run.module.sys.entity.SysUserRole;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 系统用户角色 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-22
 */
public interface ISysUserRoleService extends IService<SysUserRole> {

    /**
     * 保存用户对应角色
     * @param userId
     * @param roleList
     * @return
     */
    boolean userRoleSave(Long userId, List<Long> roleList);

    /**
     * 获取用户对应角色
     * @param userId
     * @return
     */
    List<Long> getUserRoleList(Long userId);

    List<String> getUserRoleCode(Long userId);
}
