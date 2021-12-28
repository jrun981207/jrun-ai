package com.ose.module.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ose.utils.OPage;
import com.ose.module.sys.mapper.SystemUserMapper;
import com.ose.module.sys.model.SystemUser;
import com.ose.module.sys.service.SystemUserService;
import com.ose.utils.PageUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;


import java.util.HashMap;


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
    @Autowired
    private SystemUserMapper systemUserMapper;

    /**
     * 查询用户信息
     * @param param
     * @return
     */
    @Override
    public PageUtils getList(HashMap<String,Object> param) {
        QueryWrapper<SystemUser> queryWrapper = new QueryWrapper<>();
        IPage<SystemUser> page = this.page(new OPage<SystemUser>().getPage(param), queryWrapper);
        return new PageUtils(page);
    }
}
