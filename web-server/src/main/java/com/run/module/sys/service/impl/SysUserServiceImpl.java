package com.run.module.sys.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.Vo.SelectVo;
import com.run.config.AppConfig;
import com.run.exception.RunException;
import com.run.module.sale.entity.SaleChatTraffic;
import com.run.module.sys.entity.BO.UserBO;
import com.run.module.sys.entity.SysUser;
import com.run.module.sys.mapper.SysUserMapper;
import com.run.module.sys.service.ISysUserRoleService;
import com.run.module.sys.service.ISysUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
    @Autowired
    private AppConfig appConfig;
    @Autowired
    private ISysUserRoleService userRoleService;
    /**
     * 用户分布列表
     * @param map
     * @return
     */
    @Override
    public IPage page(Map<String, Object> map) {
        LambdaQueryWrapper<SysUser> lambda = new QueryWrapper<SysUser>().lambda();
        lambda.orderByDesc(SysUser::getId);
        IPage<SysUser> page = this.page(new OPage<SysUser>().getPage(map), lambda);
        List<SysUser> records = page.getRecords();
        if(CollectionUtils.isNotEmpty(records)){
            records.forEach(sysUser -> {
                sysUser.setRoleList(userRoleService.getUserRoleList(sysUser.getId()));
            });
        }
        return page;
    }

    /**
     * 用户下拉选择数据查询
     * @param map
     * @return
     */
    @Override
    public List<SelectVo> selectAll(Map<String, Object> map) {
        ArrayList<SelectVo> selectVoList = new ArrayList<>();
        LambdaQueryWrapper<SysUser> lambda = new QueryWrapper<SysUser>().lambda();
        List<SysUser> userList = this.list(lambda);
        if(CollectionUtils.isNotEmpty(userList)){
            userList.forEach(sysUser -> {
                SelectVo selectVo = new SelectVo();
                selectVo.setValue(sysUser.getId());
                selectVo.setLabel(sysUser.getUserName());
                selectVoList.add(selectVo);
            });
        }
        return selectVoList;
    }

    /**
     * 添加用户
     * @param userBO
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysUser create(UserBO userBO) {
        SysUser sysUser = new SysUser();
        BeanUtil.copyProperties(userBO,sysUser);
        this.save(sysUser);
        //保存用户对应角色
        userRoleService.userRoleSave(sysUser.getId(),userBO.getRoleList());
        return sysUser;
    }

    /**
     * 查询用户信息
     * @param id
     * @return
     */
    @Override
    public SysUser get(Long id) {
        return this.getById(id);
    }

    /**
     * 修改用户
     * @param userBO
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysUser modify(UserBO userBO) {
        SysUser sysUser = new SysUser();
        BeanUtil.copyProperties(userBO,sysUser);
        //当用户密码为空时不更新密码
        if(StrUtil.isEmptyIfStr(userBO.getPassword())){
            sysUser.setPassword(null);
        }
        this.updateById(sysUser);
        //保存用户对应角色
        userRoleService.userRoleSave(sysUser.getId(),userBO.getRoleList());
        return sysUser;
    }

    /**
     * 删除用户
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        this.removeById(id);
        return true;
    }
}
