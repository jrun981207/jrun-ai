package com.ose.module.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ose.module.sys.bo.SysUserBo;
import com.ose.module.sys.entity.SysUser;
import com.ose.module.sys.vo.SysUserVo;
import com.ose.utils.PageUtils;

import java.util.HashMap;

/**
 * <p>
 * 用户表  服务类
 * </p>
 *
 * @author astupidcoder
 * @since 2021-10-04
 */
public interface SysUserService extends IService<SysUser> {
    /**
     * 获取用户
     * @return
     */
    PageUtils getList(HashMap<String,Object> param);

    SysUserVo saveUser(SysUserBo sysUserBo);

}
