package com.run.module.sys.controller;


import com.run.module.sys.service.ISysUserService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 用户表  前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-03-10
 */
@RestController
@RequestMapping("/sys/user/")
public class SysUserController {
    @Autowired
    private ISysUserService sysUserService;

    /**
     * 查询用户信息
     * @param id
     * @return
     */
    @GetMapping("get")
    public R get(@RequestParam Long id){
        return R.ok(sysUserService.get(id));
    }

}
