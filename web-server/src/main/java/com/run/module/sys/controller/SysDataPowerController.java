package com.run.module.sys.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sys.entity.SysDataPower;
import com.run.module.sys.service.ISysDataPowerService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * 数据权限表 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-06-09
 */
@RestController
@RequestMapping("/sys/data-power/")
public class SysDataPowerController {
    @Autowired
    private ISysDataPowerService dataPowerService;

    /**
     * 列表分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:dataPower:page")
    @GetMapping("page")
    public R Page(@RequestParam HashMap<String, Object> param) {
        return R.ok(dataPowerService.page(param));
    }

    /**
     * 查询所有数据
     * @return
     */
    @SaCheckLogin
    @GetMapping("all-list")
    public R getAllList(){
        return R.ok(dataPowerService.allTreeList());
    }

    /**
     * 添加数据权限
     *
     * @param dataPower
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:dataPower:create")
    @PostMapping("create")
    public R create(@RequestBody SysDataPower dataPower) {
        return R.ok(dataPowerService.create(dataPower));
    }

    /**
     * 查询数据权限
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:dataPower:info")
    @GetMapping("info/{id}")
    public R info(@PathVariable("id") Long id) {
        return R.ok(dataPowerService.info(id));
    }

    /**
     * 更新数据权限
     *
     * @param dataPower
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:dataPower:update")
    @PostMapping("update")
    public R update(@RequestBody SysDataPower dataPower) {
        return R.ok(dataPowerService.update(dataPower));
    }

    /**
     * 删除数据权限
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:dataPower:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        dataPowerService.delete(id);
        return R.ok();
    }

    /**
     * 系统表查询
     *
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:dataPower:table")
    @GetMapping("table")
    public R table() {
        return R.ok(dataPowerService.sysTableAll());
    }

    /**
     * 系统表对应字段查询
     *
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:dataPower:tableColumn")
    @GetMapping("table-column")
    public R tableColumn(@RequestParam HashMap<String, Object> param) {
        return R.ok(dataPowerService.sysTableColumn(param));
    }

}
