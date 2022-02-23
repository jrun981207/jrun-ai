package com.ose.module.sys.controller;


import cn.dev33.satoken.annotation.SaCheckLogin;
import com.ose.module.sys.service.SysRoleService;
import com.ose.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

/**
 * <p>
 * 系统角色表 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-02-23
 */
@RestController
@RequestMapping("/sys/role/")
public class SysRoleController {
    @Autowired
    private SysRoleService sysRoleService;

    /**
     * 获取菜单树
     * @param params
     * @return
     */
    @SaCheckLogin
    @GetMapping("list")
    public R roleList(@RequestParam HashMap<String, Object> params){
        return R.ok().put(sysRoleService.roleList(params));
    }

}
