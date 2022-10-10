package com.run.module.sys.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sys.service.ISysAreaService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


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
     * 查询所有数据
     * @return
     */
    @SaCheckLogin
    @GetMapping("all-list")
    @SaCheckPermission("sys:area:allList")
    public R getAllList(@RequestParam Map<String,Object> param){
        return R.ok(areaService.allTreeList(param));
    }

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
