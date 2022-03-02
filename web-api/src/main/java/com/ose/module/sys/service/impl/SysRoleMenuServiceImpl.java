package com.ose.module.sys.service.impl;

import com.ose.module.sys.entity.SysRoleMenu;
import com.ose.module.sys.mapper.SysRoleMenuMapper;
import com.ose.module.sys.service.SysRoleMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 系统角色菜单表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-02
 */
@Service
@Primary
public class SysRoleMenuServiceImpl extends ServiceImpl<SysRoleMenuMapper, SysRoleMenu> implements SysRoleMenuService {

}
