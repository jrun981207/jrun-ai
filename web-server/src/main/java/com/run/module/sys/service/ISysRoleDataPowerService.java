package com.run.module.sys.service;

import com.run.module.sys.entity.SysRoleDataPower;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 系统角色数据权限表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-06-17
 */
public interface ISysRoleDataPowerService extends IService<SysRoleDataPower> {
    /**
     * 角色添加、修改 添加数据权限
     * @param id
     * @param dataPowerList
     * @return
     */
    boolean roleDataPowerSave(Long id, List<Long> dataPowerList);

    /**
     * 角色删除 删除数据权限
     * @param roleId
     * @return
     */
    boolean deleteDataPower(Long roleId);

    /**
     * 通过角色ID查询对应数据权限
     * @param id
     * @return
     */
    List<Long> getRoleDataPowerList(Long id);
}
