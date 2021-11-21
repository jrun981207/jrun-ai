package com.ose.module.sys.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ose.module.sys.model.SystemUser;
import com.ose.module.sys.model.bo.LoginBO;
import com.ose.module.sys.model.bo.SystemUserBo;
import com.ose.module.sys.model.vo.UserInfoVO;
import com.ose.module.sys.model.vo.LoginsVO;
import com.ose.module.sys.model.vo.UsersVO;

/**
 * <p>
 * 用户表  服务类
 * </p>
 *
 * @author astupidcoder
 * @since 2021-10-04
 */
public interface SystemUserService extends IService<SystemUser> {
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
    LoginsVO login(LoginBO loginBO);

    /**
     * 获取当前用户信息
     * @return
     */
    UserInfoVO getAdminInfo();


    Page<SystemUser> getList();
}
