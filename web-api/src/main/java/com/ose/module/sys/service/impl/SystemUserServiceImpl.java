package com.ose.module.sys.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ose.module.sys.model.vo.AdminInfoVo;
import com.ose.module.sys.model.vo.PermissionsVO;
import org.n3r.idworker.Sid;
import com.ose.exception.OSEException;
import com.ose.module.sys.mapper.SystemUserMapper;
import com.ose.module.sys.model.SystemUser;
import com.ose.module.sys.model.bo.LoginBO;
import com.ose.module.sys.model.bo.SystemUserBo;
import com.ose.module.sys.model.vo.LoginVO;
import com.ose.module.sys.model.vo.UsersVO;
import com.ose.module.sys.service.SystemUserService;
import com.ose.utils.JsonUtils;
import com.ose.utils.MD5Utils;
import com.ose.utils.RedisOperator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 用户表  服务实现类
 * </p>
 *
 * @author astupidcoder
 * @since 2021-10-04
 */
@Service
@Primary
public class SystemUserServiceImpl extends ServiceImpl<SystemUserMapper, SystemUser> implements SystemUserService {
    private final Logger logger = LoggerFactory.getLogger(SystemUserServiceImpl.class);
    public static final String REDIS_USER_TOKEN = "redis_user_token";
    @Autowired
    private SystemUserMapper systemUserMapper;
    @Autowired
    private RedisOperator redisOperator;
    @Autowired
    private Sid sid;

    @Override
    public UsersVO register(SystemUserBo systemUserBo) {
        String username = systemUserBo.getUsername();
        String password = systemUserBo.getPassword();
        String confirmPassword = systemUserBo.getConfirmPassword();
        //判断用户名和密码不能为空
        if (StringUtils.isBlank(username) || StringUtils.isBlank(password) || StringUtils.isBlank(confirmPassword)) {
            throw new OSEException("用户名或密码不能为空");
        }
        //查询用户名是否存在
        QueryWrapper<SystemUser> userQuery = new QueryWrapper<>();
        userQuery.eq("user_name", username);
        SystemUser userOne = this.getOne(userQuery);
        if (userOne != null) {
            throw new OSEException("用户名已经存在");
        }
        //密码长度不能小于6位
        if (password.length() < 6) {
            throw new OSEException("密码长度不能小于6位");
        }
        //判断两次密码是否一致
        if (!password.equals(confirmPassword)) {
            throw new OSEException("两次密码不一致");
        }
        SystemUser systemUser = new SystemUser();
        systemUser.setId(sid.nextShort());
        systemUser.setUserName(username);
        try {
            systemUser.setPassword(MD5Utils.getMD5Str(password));
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println(String.format("插入前[%s]", JsonUtils.objectToJson(systemUser)));
        this.save(systemUser);
        System.out.println(String.format("插入后[%s]", JsonUtils.objectToJson(systemUser)));
        return null;
    }

    /**
     * 用户登录
     *
     * @param loginBO
     * @return
     */
    @Override
    public LoginVO login(LoginBO loginBO) {
        String username = loginBO.getUsername();
        String password = loginBO.getPassword();
        if (StringUtils.isBlank(username)) {
            throw new OSEException("用户名不能为空");
        }
        if (StringUtils.isBlank(password)) {
            throw new OSEException("密码不能为空");
        }
        QueryWrapper<SystemUser> userQuery = new QueryWrapper<>();
        userQuery.eq("user_name", username);
        try {
            userQuery.eq("password", MD5Utils.getMD5Str(password));
        } catch (Exception e) {
            e.printStackTrace();
            logger.error(e.getMessage(), e);
        }
        SystemUser user = this.getOne(userQuery);
        if (user == null) {
            throw new OSEException("用户名或密码不正确");
        }
        StpUtil.login(user.getId());
        LoginVO loginVO = new LoginVO();
        loginVO.setToken(StpUtil.getTokenValue());
        return loginVO;
    }

    @Override
    public AdminInfoVo getAdminInfo() {
        //获取用户ID
        String loginId = (String) StpUtil.getLoginId();
        //获取当前用户对象
        SystemUser user = this.getById(loginId);
        // 创建返回对象
        AdminInfoVo adminInfoVo = new AdminInfoVo();
        adminInfoVo.setUserId(user.getId());//用户ID
        adminInfoVo.setUserName(user.getUserName());//用户名称
        adminInfoVo.setAvatar("");//头像地址
        adminInfoVo.setDesc("manager");
        adminInfoVo.setPassword(user.getPassword());//密码
        adminInfoVo.setToken(StpUtil.getTokenValue());//当前用户toke
        List<PermissionsVO> permissionsList = new ArrayList<>();
        PermissionsVO permissionsVo = new PermissionsVO();
        permissionsVo.setLabel("主控台");
        permissionsVo.setValue("dashboard_console");
        permissionsList.add(permissionsVo);
        PermissionsVO permissionsOne = new PermissionsVO();
        permissionsOne.setLabel("监控页");
        permissionsOne.setValue("dashboard_monitor");
        permissionsList.add(permissionsOne);
        PermissionsVO permissionsOwe = new PermissionsVO();
        permissionsOwe.setLabel("工作台");
        permissionsOwe.setValue("dashboard_workplace");
        permissionsList.add(permissionsOwe);
        PermissionsVO permissionsFle = new PermissionsVO();
        permissionsFle.setLabel("基础列表");
        permissionsFle.setValue("basic_list");
        permissionsList.add(permissionsFle);
        adminInfoVo.setPermissions(permissionsList);
        return adminInfoVo;
    }


    @Override
    public Page<SystemUser> getList() {
        Page<SystemUser> systemUserPage = new Page<>(1, 5);
        QueryWrapper<SystemUser> queryWrapper = new QueryWrapper<>();
        Page<SystemUser> systemUser = systemUserMapper.selectPage(systemUserPage, queryWrapper);
        return systemUser;
    }
}
