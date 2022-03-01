package com.ose.module.sys.controller;


import com.ose.module.sys.bo.SysMenuBo;
import com.ose.module.sys.service.SysMenuService;
import com.ose.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import org.springframework.stereotype.Controller;

import java.util.HashMap;

/**
 * <p>
 * 系统菜单表 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-02-28
 */
@RestController
@RequestMapping("/sys/menu/")
public class SysMenuController {
    @Autowired
    private SysMenuService sysMenuService;

    /**
     * 获取菜单tree列表
     * @param params
     * @return
     */
    @GetMapping("tree-list")
    private R menuTreeList(@RequestParam HashMap<String,Object> params){
        return R.ok(sysMenuService.menuTreeList(params));
    }
    /**
     * 获取菜单列表
     * @param params
     * @return
     */
    @GetMapping("tree")
    private R menu(@RequestParam HashMap<String,Object> params){
        return R.ok(sysMenuService.menu(params));
    }

    /**
     * 菜单保存
     * @param menuBo
     * @return
     */
    @PostMapping("save")
    private R menuSave(@RequestBody SysMenuBo menuBo){
        sysMenuService.saveMenu(menuBo);
       return R.ok();
    }

    /**
     * 菜单修改
     * @param menuBo
     * @return
     */
    @PostMapping("update")
    private R menuUpdate(@RequestBody SysMenuBo menuBo){
        sysMenuService.updateMenu(menuBo);
        return R.ok();
    }

}
