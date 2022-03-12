package com.run.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.run.Bo.LonginBo;
import com.run.Vo.LonginVo;
import com.run.exception.RunException;
import com.run.module.sys.entity.SysUser;
import com.run.module.sys.service.ISysUserService;
import com.run.service.IAccountService;
import lombok.SneakyThrows;
import mybatis.mate.annotation.Algorithm;
import mybatis.mate.config.EncryptorProperties;
import mybatis.mate.encrypt.IEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
@Primary
public class AccountServiceImpl implements IAccountService {
    @Autowired
    private ISysUserService sysUserService;
    @Resource
    private IEncryptor encryptor;
    @Resource
    private EncryptorProperties encryptorProperties;

    @SneakyThrows
    @Override
    public LonginVo login(LonginBo longinBo) {
        String username = longinBo.getUsername();
        String password = longinBo.getPassword();
        if(StringUtils.isBlank(username)){
           throw new RunException("用户名不能为空");
        }
        if(StringUtils.isBlank(password)){
            throw new RunException("密码不能为空");
        }
        LambdaQueryWrapper<SysUser> lambdaQuery = new QueryWrapper<SysUser>().lambda();
        //用户名
        lambdaQuery.eq(SysUser::getUserName,username);
        //密码，对其密码明文进行加密再查询
        lambdaQuery.eq(SysUser::getPassword,encryptor.encrypt(Algorithm.MD5_32,encryptorProperties.getPassword(), encryptorProperties.getPublicKey(),password,null));
        //查询用户
        SysUser user = sysUserService.getOne(lambdaQuery);
        //判断是否存在
        if(user == null){
            throw new RunException("用户名或密码不正确");
        }
        //注销 防止两人同时登录一账号
        StpUtil.logout(user.getId(),"PC");
        //设置登录信息
        StpUtil.login(user.getId(),"PC");
        //设置当前用户信息到缓存中
        StpUtil.getSession().set("user",user);
        //设置返回信息
        LonginVo rLogin = new LonginVo();
        rLogin.setToken(StpUtil.getTokenValue());
        return rLogin;
    }
}
