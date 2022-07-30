package com.run.module.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.exception.RunException;
import com.run.module.sys.entity.SysRoleDataPower;
import com.run.module.sys.mapper.SysRoleDataPowerMapper;
import com.run.module.sys.service.ISysRoleDataPowerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 系统角色数据权限表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-06-17
 */
@Service
@Primary
public class SysRoleDataPowerServiceImpl extends ServiceImpl<SysRoleDataPowerMapper, SysRoleDataPower> implements ISysRoleDataPowerService {

    /**
     * 角色添加 数据权限保存
     * @param roleId
     * @param dataPowerList
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean roleDataPowerSave(Long roleId, List<Long> dataPowerList) {
        //删除原数据
        this.remove(new QueryWrapper<SysRoleDataPower>().lambda().eq(SysRoleDataPower::getRoleId,roleId));
        //保存新数据
        if(CollectionUtils.isNotEmpty(dataPowerList)){
            dataPowerList.forEach(dataPower ->{
                SysRoleDataPower roleDataPower = new SysRoleDataPower();
                roleDataPower.setRoleId(roleId);
                roleDataPower.setDataPowerId(dataPower);
                this.save(roleDataPower);
            });
        }
        return true;
    }

    /**
     * 角色删除 删除对应数据权限
     * @param roleId
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean deleteDataPower(Long roleId) {
        this.remove(new QueryWrapper<SysRoleDataPower>().lambda().eq(SysRoleDataPower::getRoleId,roleId));
        return true;
    }

    @Override
    public List<Long> getRoleDataPowerList(Long id) {
        List<Long> dataPowerList= null;
        List<SysRoleDataPower> roleDataPowerList = this.list(new QueryWrapper<SysRoleDataPower>().lambda().eq(SysRoleDataPower::getRoleId, id));
        if(CollectionUtils.isNotEmpty(roleDataPowerList)){
            dataPowerList = new ArrayList<>();
            for (SysRoleDataPower dataPower : roleDataPowerList) {
                dataPowerList.add(dataPower.getDataPowerId());
            }
        }
        return dataPowerList;
    }
}
