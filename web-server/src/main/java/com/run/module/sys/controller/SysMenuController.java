package com.run.module.sys.controller;


import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sys.entity.SysMenu;
import com.run.module.sys.service.ISysMenuService;
import com.run.module.sys.service.ISysUserService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 系统菜单表 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-03-13
 */
@RestController
@RequestMapping("/sys/menu/")
public class SysMenuController {
    @Autowired
    private ISysMenuService sysMenuService;

    /**
     * 查询所有数据
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:menu:allList")
    @GetMapping("all-list")
    public R getAllList(@RequestParam Map<String,Object> param){
       return R.ok(sysMenuService.allTreeList(param));
    }

    /**
     * 创建菜单
     * @param sysMenu
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:menu:allList")
    @PostMapping("create")
    public R create(@RequestBody SysMenu sysMenu){
        return R.ok(sysMenuService.create(sysMenu));
    }

    /**
     * 菜单更新
     * @param sysMenu
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:menu:update")
    @PostMapping("update")
    public R update(@RequestBody SysMenu sysMenu){
        return R.ok(sysMenuService.modify(sysMenu));
    }

    @SaCheckLogin
    @SaCheckPermission("sys:menu:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id){
        sysMenuService.delete(id);
        return R.ok();
    }
}
