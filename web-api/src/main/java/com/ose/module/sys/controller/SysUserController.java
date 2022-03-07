package com.ose.module.sys.controller;


import com.ose.module.sys.bo.SysUserBo;
import com.ose.module.sys.service.SysUserService;
import com.ose.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

/**
 * <p>
 * 用户表  前端控制器
 * </p>
 *
 * @author astupidcoder
 * @since 2021-10-04
 */
@RestController
@RequestMapping("/sys/user/")
public class SysUserController {
    @Autowired
    private SysUserService userService;

    /**
     * 获取用户列表
     * @param params
     * @return
     */
    @GetMapping("list")
    public R userList(@RequestParam HashMap<String, Object> params){
        return R.ok(userService.getList(params));
    }

    /**
     * 用户保存
     * @param sysUserBo
     * @return
     */
    @PostMapping("save")
    public R userSave(@RequestBody SysUserBo sysUserBo){
        return R.ok(userService.saveUser(sysUserBo));

    }

}
