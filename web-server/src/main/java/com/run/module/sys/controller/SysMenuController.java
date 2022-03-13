package com.run.module.sys.controller;


import com.run.module.sys.service.ISysMenuService;
import com.run.module.sys.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 系统菜单表 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-03-13
 */
@RestController
@RequestMapping("/sys/menu")
public class SysMenuController {
    @Autowired
    private ISysMenuService sysMenuService;
}
