package com.ose.module.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ose.exception.OSEException;
import com.ose.module.sys.mapper.SystemUserMapper;
import com.ose.module.sys.model.SystemUser;
import com.ose.module.sys.model.bo.LoginBO;
import com.ose.module.sys.model.bo.SystemUserBo;
import com.ose.module.sys.model.vo.UsersVO;
import com.ose.module.sys.service.SystemUserService;
import com.ose.utils.MD5Utils;
import com.ose.utils.R;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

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
    private final Logger logger  = LoggerFactory.getLogger(SystemUserServiceImpl.class);
    @Autowired
    private SystemUserMapper systemUserMapper;
    @Override
    public UsersVO register(SystemUserBo systemUserBo) {
        String username = systemUserBo.getUsername();
        String password = systemUserBo.getPassword();
        String confirmPassword = systemUserBo.getConfirmPassword();
        //判断用户名和密码不能为空
        if(StringUtils.isBlank(username) || StringUtils.isBlank(password) || StringUtils.isBlank(confirmPassword)){
            throw new OSEException("用户名或密码不能为空");
        }
        //查询用户名是否存在
        boolean isExist = true;
                //systemUserService.querySystemUsernameIsExist(username);
        if(isExist){
            throw new OSEException("用户名已经存在");
        }
        //密码长度不能小于6位
        if(password.length()<6){
            throw new OSEException("密码长度不能小于6位");
        }
        //判断两次密码是否一致
        if(!password.equals(confirmPassword)){
            throw new OSEException("两次密码不一致");
        }
        //实现注册
        //SystemUser systemUser = systemUserService.createSystemUser(systemUserBo);
        //生成token
        //String uniqueToken = UUID.randomUUID().toString();
        //把uniqueToken设置到redis缓存中间键中
        //redisOperator.set(REDIS_USER_TOKEN+":"+systemUser.getId(),uniqueToken);
        UsersVO usersVO = new UsersVO();
        //BeanUtils.copyProperties(systemUser,usersVO);
        //usersVO.setToken(uniqueToken);
        return null;
    }

    /**
     * 用户登录
     * @param loginBO
     * @return
     */
    @Override
    public UsersVO login(LoginBO loginBO) {
        String username = loginBO.getUsername();
        String password = loginBO.getPassword();
        if(StringUtils.isBlank(username)){
            throw new OSEException("用户名不能为空");
        }
        if (StringUtils.isBlank(password)){
            throw new OSEException("密码不能为空");
        }
        QueryWrapper<SystemUser> userQuery = new QueryWrapper<>();
        userQuery.eq("user_name", username);
        try {
            userQuery.eq("password",MD5Utils.getMD5Str(password));
        } catch (Exception e) {
            e.printStackTrace();
        }
        SystemUser user = this.getOne(userQuery);
        if(user == null){
            throw new OSEException("用户名或密码不正确");
        }
        return null;
    }

    @Override
    public Page<SystemUser> getList() {
        Page<SystemUser> systemUserPage = new Page<>(1,5);
        QueryWrapper<SystemUser> queryWrapper = new QueryWrapper<>();
        Page<SystemUser> systemUser = systemUserMapper.selectPage(systemUserPage, queryWrapper);
        return systemUser;
    }
}
