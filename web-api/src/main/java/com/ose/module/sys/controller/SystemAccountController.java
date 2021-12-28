package com.ose.module.sys.controller;


import com.ose.module.sys.model.bo.LoginBO;
import com.ose.module.sys.model.bo.SystemUserBo;
import com.ose.module.sys.service.SystemAccountService;
import com.ose.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *  账号前端控制器
 * </p>
 *
 * @author astupidcoder
 * @since 2021-12-25
 */
@RestController
@RequestMapping("/sys/account")
public class SystemAccountController {
    @Autowired
    private SystemAccountService accountService;


    /**
     * PC端注册
     *
     * @param systemUserBo
     * @return
     */
    @PostMapping("/register")
    public R register(@RequestBody SystemUserBo systemUserBo) {
        return R.ok(accountService.register(systemUserBo));
    }

    /**
     * PC登录
     *
     * @param loginBO
     * @return
     */
    @PostMapping("/login")
    public R login(@RequestBody LoginBO loginBO) {
        return R.ok(accountService.login(loginBO));
    }

    /**
     * PC端获取当前用户信息
     *
     * @return
     */
    @GetMapping("/admin_info")
    public R adminInfo() {
        return R.ok(accountService.getAdminInfo());
    }

}
