package com.run.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.run.Bo.LonginBo;
import com.run.service.IAccountService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 登录 前端控制器
 * @author Jrun
 * @since 2022-03-10
 */
@RestController
@RequestMapping("/account/")
public class AccountController {
    @Autowired
    private IAccountService accountService;

    /**
     * PC端 登录
     * @param longinBo
     * @return
     */
    @PostMapping("login")
    public R login(@RequestBody LonginBo longinBo){
        return R.ok(accountService.login(longinBo));
    }

    /**
     * pc端 登录获取用户信息
     * @return
     */
    @SaCheckLogin
    @GetMapping("info")
    public R info(){
        return R.ok(accountService.info());
    }

    /**
     * pc端 登录获取用户菜单数据
     * @return
     */
    @SaCheckLogin
    @GetMapping("menus")
    public R menus(){
        return R.ok(accountService.menus());
    }
}
