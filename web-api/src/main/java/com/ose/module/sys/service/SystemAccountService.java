package com.ose.module.sys.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ose.module.sys.model.SystemUser;
import com.ose.module.sys.model.bo.LoginBO;
import com.ose.module.sys.model.bo.SystemUserBo;
import com.ose.module.sys.model.vo.AdminInfoVo;
import com.ose.module.sys.model.vo.LoginVO;
import com.ose.module.sys.model.vo.UsersVO;

/**
 * <p>
 * 用户表  服务类
 * </p>
 *
 * @author astupidcoder
 * @since 2021-10-04
 */
public interface SystemAccountService extends IService<SystemUser> {
    /**
     * 用户注册
     * @param systemUserBo
     * @return
     */
    UsersVO register(SystemUserBo systemUserBo);

    /**
     * 用户登录
     * @param loginBO
     * @return
     */
    LoginVO login(LoginBO loginBO);

    /**
     * 获取用户信息
     * @return
     */
    AdminInfoVo getAdminInfo();
}
