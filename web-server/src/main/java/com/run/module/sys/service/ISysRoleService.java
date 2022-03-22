package com.run.module.sys.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.sys.entity.BO.RoleBo;
import com.run.module.sys.entity.SysRole;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 系统角色表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-21
 */
public interface ISysRoleService extends IService<SysRole> {

    /**
     * 角色分页查询
     * @param param
     * @return
     */
    IPage<SysRole> page(Map<String,Object> param);

    /**
     * 查询所有角色
     * @param param
     * @return
     */
    List<SysRole> allList(Map<String,Object> param);

    /**
     * 创建角色
     * @param roleBo
     * @return
     */
    SysRole create(RoleBo roleBo);

    /**
     * 更新角色
     * @param roleBo
     * @return
     */
    SysRole update(RoleBo roleBo);

    /**
     * 删除数据
     * @param id
     * @return
     */
    boolean delete(Long id);
}
