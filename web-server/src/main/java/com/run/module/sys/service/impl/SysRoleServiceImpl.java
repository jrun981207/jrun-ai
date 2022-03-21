package com.run.module.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.sys.entity.SysRole;
import com.run.module.sys.mapper.SysRoleMapper;
import com.run.module.sys.service.ISysRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * <p>
 * 系统角色表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-21
 */
@Service
@Primary
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements ISysRoleService {

    /**
     * 角色分页查询
     * @param param
     * @return
     */
    @Override
    public IPage<SysRole> page(Map<String, Object> param) {
        LambdaQueryWrapper<SysRole> lambda = new QueryWrapper<SysRole>().lambda();
        return this.page(new OPage<SysRole>().getPage(param),lambda);
    }
}
