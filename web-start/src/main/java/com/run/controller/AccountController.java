package com.run.controller;

import com.run.Bo.LonginBo;
import com.run.service.IAccountService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
