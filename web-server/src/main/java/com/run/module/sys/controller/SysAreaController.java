package com.run.module.sys.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sys.service.ISysAreaService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


/**
 * <p>
 * 行政区域 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-10-09
 */
@RestController
@RequestMapping("/sys/area")
public class SysAreaController {
    @Autowired
    private ISysAreaService areaService;

    /**
     * 同步高德数据
     *
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:area:gordes")
    @GetMapping("gordes")
    public R gordes() {
        return R.ok(areaService.gordes());
    }

}
