package com.ose.module.sys.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ose.module.sys.bo.SysUserBo;
import com.ose.module.sys.service.SysUserRoleService;
import com.ose.module.sys.vo.SysUserVo;
import com.ose.utils.OPage;
import com.ose.module.sys.mapper.SysUserMapper;
import com.ose.module.sys.entity.SysUser;
import com.ose.module.sys.service.SysUserService;
import com.ose.utils.PageUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;


import java.util.HashMap;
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
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
    private final Logger logger = LoggerFactory.getLogger(SysUserServiceImpl.class);
    @Autowired
    private SysUserRoleService sysUserRoleService;

    /**
     * 查询用户信息
     * @param param
     * @return
     */
    @Override
    public PageUtils getList(HashMap<String,Object> param) {
        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        IPage<SysUser> page = this.page(new OPage<SysUser>().getPage(param), queryWrapper);
        List<SysUser> records = page.getRecords();
        if(CollectionUtils.isNotEmpty(records)){
            for (SysUser record : records) {
                record.setRoleList(sysUserRoleService.getUserRoleList(record.getId()));
            }
        }
        return new PageUtils(page);
    }

    @Override
    public SysUserVo saveUser(SysUserBo sysUserBo) {
        //新增验证
        saveVerify(sysUserBo);
        SysUser sysUser = new SysUser();
        //复制数据
        BeanUtil.copyProperties(sysUserBo,sysUser);
        //保存数据
        this.save(sysUser);
        //保存用户角色数据
        sysUserRoleService.userRoleSave(sysUser.getId(),sysUserBo.getRoleList());
        SysUserVo sysUserVo = new SysUserVo();
        BeanUtil.copyProperties(sysUser,sysUserVo);
        sysUserVo.setRoleList(sysUserBo.getRoleList());
        return sysUserVo;
    }

    /****************************************** 私有方法 **************************************************/
    private void saveVerify(SysUserBo sysUserBo){

    }
}
