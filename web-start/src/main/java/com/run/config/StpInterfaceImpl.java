package com.run.config;

import cn.dev33.satoken.stp.StpInterface;
import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.module.enums.common.WhetherEnum;
import com.run.module.sys.entity.SysUser;
import com.run.module.sys.entity.VO.AuthVo;
import com.run.module.sys.service.ISysRoleMenuService;
import com.run.module.sys.service.ISysUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 自定义权限验证接口扩展
 */
@Component
public class StpInterfaceImpl implements StpInterface {
    @Autowired
    private ISysRoleMenuService roleMenuService;
    @Autowired
    private ISysUserRoleService userRoleService;

    /**
     * 返回一个账号所拥有的权限码集合（所有菜单集合码）
     * @param o
     * @param s
     * @return
     */
    @Override
    public List<String> getPermissionList(Object o, String s) {
        SysUser user = (SysUser) StpUtil.getSession().get("user");
        List<AuthVo> permissions = user.getPermissions();
        List<String> authList = new ArrayList<>();
        if(CollectionUtils.isNotEmpty(permissions)){
            permissions.forEach(menuAuth ->{
                authList.add(menuAuth.getValue());
            });
        }
        return authList;
    }

    /**
     * 返回一个账号所拥有的角色标识集合
     * @param o
     * @param s
     * @return
     */
    @Override
    public List<String> getRoleList(Object o, String s) {
        Long userId = (Long) StpUtil.getLoginId();
        return userRoleService.getUserRoleCode(userId);
    }
}
