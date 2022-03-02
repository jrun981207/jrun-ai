package com.ose.module.sys.service.impl;

import cn.dev33.satoken.fun.SaFunction;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.PageUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ose.module.sys.bo.SysRoleBo;
import com.ose.module.sys.entity.SysRole;
import com.ose.module.sys.mapper.SysRoleMapper;
import com.ose.module.sys.service.SysRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ose.module.sys.vo.SysRoleVo;
import com.ose.utils.OPage;
import com.ose.utils.PageUtils;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.HashMap;

/**
 * <p>
 * 系统角色表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-02
 */
@Service
@Primary
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {

    /**
     * 角色列表查询
     *
     * @param param
     * @return
     */
    @Override
    public PageUtils getList(HashMap<String, Object> param) {
        LambdaQueryWrapper<SysRole> queryWrapper = new QueryWrapper<SysRole>().lambda();
        IPage<SysRole> page = this.page(new OPage<SysRole>().getPage(param), queryWrapper);
        return new PageUtils(page);
    }

    @Override
    public SysRoleVo roleSave(SysRoleBo sysRoleBo) {
        //保存数据验证
        saveVerify(sysRoleBo);
        SysRole sysRole = new SysRole();
        //复制数据
        BeanUtil.copyProperties(sysRoleBo,sysRole);
        //保存数据
        this.save(sysRole);
        SysRoleVo sysRoleVo = new SysRoleVo();
        //复制数据
        BeanUtil.copyProperties(sysRole,sysRoleVo);
        return sysRoleVo;
    }

    @Override
    public SysRoleVo roleUpdate(SysRoleBo sysRoleBo) {
        // 修改验证数据
        updateVerify(sysRoleBo);
        //创建实体对象
        SysRole sysRole = new SysRole();
        //复制对象
        BeanUtil.copyProperties(sysRoleBo,sysRole);
        //更新数据
        this.updateById(sysRole);
        //创建VO实体对象
        SysRoleVo sysRoleVo = new SysRoleVo();
        //复制对象
        BeanUtil.copyProperties(sysRole,sysRoleVo);
        return sysRoleVo;
    }

    @Override
    public boolean roleDelete(String id) {
        deleteVerify(id);
        //删除数据
        this.removeById(id);
        return true;
    }


    /****************************************************************私有方法*********************************************/

    private boolean saveVerify(SysRoleBo sysRoleBo) {
        return true;
    }

    private boolean updateVerify(SysRoleBo sysRoleBo) {
        return true;
    }

    private boolean deleteVerify(String id) {
        return true;
    }
}
