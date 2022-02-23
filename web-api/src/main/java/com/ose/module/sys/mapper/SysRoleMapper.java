package com.ose.module.sys.mapper;

import cn.hutool.core.util.PageUtil;
import com.ose.module.sys.entity.SysRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.HashMap;

/**
 * <p>
 * 系统角色表 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-02-23
 */
public interface SysRoleMapper extends BaseMapper<SysRole> {
    PageUtil roleList(HashMap<String,Object> page);
}
