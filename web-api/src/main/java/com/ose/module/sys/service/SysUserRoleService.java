package com.ose.module.sys.service;

import com.ose.module.sys.entity.SysUserRole;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 系统用户角色 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-05
 */
public interface SysUserRoleService extends IService<SysUserRole> {

    void userRoleSave(String userId, List<String> roleList);

    List<String> getUserRoleList(String userId);
}
