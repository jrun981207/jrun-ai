package com.run.module.sys.service;

import com.run.module.sys.entity.SysUser;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 用户表  服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-10
 */
public interface ISysUserService extends IService<SysUser> {
    SysUser get(Long id);

}
