package com.run.module.sys.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.base.entity.BasePlatformManage;
import com.run.module.base.service.IBasePlatformManageService;
import com.run.module.sys.entity.SysBillNo;
import com.run.module.sys.service.ISysBillNoService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 单号表 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-08
 */
@RestController
@RequestMapping("/sys/bill-no/")
public class SysBillNoController {
    @Autowired
    private ISysBillNoService sysBillNoService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:billNo:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(sysBillNoService.page(param));
    }


    /**
     * 创建订单号
     *
     * @param sysBillNo
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:billNo:create")
    @PostMapping("create")
    public R create(@RequestBody SysBillNo sysBillNo) {
        return R.ok(sysBillNoService.create(sysBillNo));
    }

    /**
     * 更新订单号
     *
     * @param sysBillNo
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:billNo:update")
    @PostMapping("update")
    public R update(@RequestBody SysBillNo sysBillNo) {
        return R.ok(sysBillNoService.update(sysBillNo));
    }

    /**
     * 删除订单号
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:billNo:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(sysBillNoService.delete(id));
    }

}
