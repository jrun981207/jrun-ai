package com.ose.module.sys.service;

import cn.hutool.core.util.PageUtil;
import com.ose.module.sys.entity.SysRole;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ose.utils.PageUtils;

import java.util.HashMap;

/**
 * <p>
 * 系统角色表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-02-23
 */
public interface SysRoleService extends IService<SysRole> {

    /**
     * 角色列表查询
     * @param params 查询条件
     * @return
     */
    PageUtils roleList(HashMap<String,Object> params);
}
