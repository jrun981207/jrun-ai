package com.ose.module.sys.controller;


import cn.dev33.satoken.annotation.SaCheckLogin;
import com.ose.module.sys.entity.SysMenu;
import com.ose.module.sys.service.SysMenuService;
import com.ose.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.HashMap;

/**
 * <p>
 * 系统菜单表 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-02-23
 */
@RestController
@RequestMapping("/sys/menu/")
public class SysMenuController {
    @Autowired
    private SysMenuService sysMenuService;

    /**
     * 获取tree菜单列表
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @GetMapping("list")
    public R menuList(@RequestParam HashMap<String, Object> param) {
        return R.ok(sysMenuService.menuList(param));
    }

    /**
     * 菜单保存
     *
     * @param menu
     * @return
     */
    @SaCheckLogin
    @PostMapping("save")
    public R menuSave(@RequestBody SysMenu menu) {
        return R.ok(sysMenuService.menuSave(menu));
    }

    @PostMapping("update")
    public R menuUpdate(@RequestBody SysMenu menu){
        sysMenuService.menuUpdate(menu);
     return R.ok();
    }
}
