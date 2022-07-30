package com.run.config;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.module.sys.entity.SysDataPower;
import com.run.module.sys.entity.SysRole;
import com.run.module.sys.service.ISysDataPowerLineService;
import com.run.module.sys.service.ISysDataPowerService;
import com.run.module.sys.service.ISysRoleDataPowerService;
import com.run.module.sys.service.ISysRoleService;
import com.run.utils.JsonUtils;
import com.run.utils.RedisOperator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 启动时加载数据到缓存
 */
@Component
public class InitParameter implements ApplicationRunner {
    @Autowired
    private ISysRoleService roleService;
    @Autowired
    private ISysRoleDataPowerService roleDataPowerService;
    @Autowired
    private ISysDataPowerService dataPowerService;
    @Autowired
    private ISysDataPowerLineService dataPowerLineService;
    @Autowired
    private RedisOperator redisOperator;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        //加载角色数据权限
        rolePower();
    }

    private void rolePower() {
        List<SysRole> roleList = roleService.list();
        if (CollectionUtils.isNotEmpty(roleList)) {
            for (SysRole sysRole : roleList) {
                List<Long> roleDataPowerList = roleDataPowerService.getRoleDataPowerList(sysRole.getId());
                if (CollectionUtils.isNotEmpty(roleDataPowerList)) {
                    for (Long dataPowerId : roleDataPowerList) {
                        SysDataPower dataPower = dataPowerService.getById(dataPowerId);
                        redisOperator.set("sys:role:power:data:" + sysRole.getId() + ":" + dataPower.getTableName() + dataPower.getId(), JsonUtils.objectToJson(dataPowerLineService.lambdaSaleOrderLine(dataPower.getId())));
                    }
                }
            }
        }
    }
}
