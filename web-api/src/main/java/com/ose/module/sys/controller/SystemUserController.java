package com.ose.module.sys.controller;


import com.ose.module.sys.model.bo.LoginBO;
import com.ose.module.sys.model.bo.SystemUserBo;
import com.ose.module.sys.service.SystemUserService;
import com.ose.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 用户表  前端控制器
 * </p>
 *
 * @author astupidcoder
 * @since 2021-10-04
 */
@RestController
@RequestMapping("/sys/system-user")
public class SystemUserController {
    @Autowired
    private SystemUserService systemUserService;

    /**
     * PC端注册
     *
     * @param systemUserBo
     * @return
     */
    @PostMapping("/register")
    public R register(@RequestBody SystemUserBo systemUserBo) {
        return R.ok(systemUserService.register(systemUserBo));
    }

    /**
     * PC登录
     *
     * @param loginBO
     * @return
     */
    @PostMapping("/login")
    public R login(@RequestBody LoginBO loginBO) {
        return R.ok(systemUserService.login(loginBO));
    }

 /**
     * PC登录
     *
     * @param id
     * @return
     */
    @GetMapping("/admin_info/{id}")
    public R adminInfo(@PathVariable("id") String id) {
        System.out.println(id);
        return R.ok();
    }

}
