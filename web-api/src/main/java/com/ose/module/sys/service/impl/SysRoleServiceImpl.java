package com.ose.module.sys.service.impl;


import cn.hutool.core.util.PageUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ose.module.sys.entity.SysRole;
import com.ose.module.sys.entity.SystemDictionary;
import com.ose.module.sys.mapper.SysRoleMapper;
import com.ose.module.sys.service.SysRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ose.utils.OPage;
import com.ose.utils.PageUtils;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.HashMap;

/**
 * <p>
 * 系统角色表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-02-23
 */
@Service
@Primary
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {

    @Override
    public PageUtils roleList(HashMap<String, Object> param) {
        LambdaQueryWrapper<SysRole> queryWrapper = new QueryWrapper<SysRole>().lambda();
        IPage<SysRole> page = this.page(new OPage<SysRole>().getPage(param), queryWrapper);
        return new PageUtils(page);
    }
}
