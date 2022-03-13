package com.run.module.sys.service.impl;

import com.run.module.sys.entity.SysMenu;
import com.run.module.sys.mapper.SysMenuMapper;
import com.run.module.sys.service.ISysMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 系统菜单表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-13
 */
@Service
@Primary
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements ISysMenuService {

}
