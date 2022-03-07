package com.ose.module.sys.service;

import cn.hutool.core.util.PageUtil;
import com.ose.module.sys.bo.SysRoleBo;
import com.ose.module.sys.entity.SysRole;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ose.module.sys.vo.SysRoleListVo;
import com.ose.module.sys.vo.SysRoleVo;
import com.ose.utils.PageUtils;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 系统角色表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-02
 */
public interface SysRoleService extends IService<SysRole> {

    /**
     * 角色列表查询
     *
     * @param param
     * @return
     */
    PageUtils getList(HashMap<String, Object> param);

    List<SysRoleListVo> getAllList(HashMap<String, Object> param);

    SysRoleVo roleSave(SysRoleBo sysRoleBo);

    SysRoleVo roleUpdate(SysRoleBo sysRoleBo);

    boolean roleDelete(String id);

}
