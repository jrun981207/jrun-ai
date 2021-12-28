package com.ose.module.sys.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ose.module.sys.model.SystemUser;
import com.ose.module.sys.model.bo.LoginBO;
import com.ose.module.sys.model.bo.SystemUserBo;
import com.ose.module.sys.service.SystemUserService;
import com.ose.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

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
public class SystemUserController {
    @Autowired
    private SystemUserService userService;

    /**
     * 获取用户列表
     * @param params
     * @return
     */
    @GetMapping("list")
    public R userList(@RequestParam HashMap<String, Object> params){
        return R.ok(userService.getList(params));
    }




}
