package com.run.module.sys.service.impl;

import com.run.module.sys.entity.SysUser;
import com.run.module.sys.mapper.SysUserMapper;
import com.run.module.sys.service.ISysUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户表  服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-10
 */
@Service
@Primary
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements ISysUserService {

    /**
     * 查询用户信息
     * @param id
     * @return
     */
    @Override
    public SysUser get(Long id) {
        return this.getById(id);
    }
}
