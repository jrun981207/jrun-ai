package com.run.module.sys.controller;


import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sys.entity.BO.UserBO;
import com.run.module.sys.service.ISysUserService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 用户表  前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-03-10
 */
@RestController
@RequestMapping("/sys/user/")
public class SysUserController {
    @Autowired
    private ISysUserService sysUserService;

    /**
     * 查询用户分页信息
     *
     * @param map
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:user:page")
    @GetMapping("page")
    public R getPage(@RequestParam Map<String, Object> map) {
        return R.ok(sysUserService.page(map));
    }

    /**
     * 用户下拉选择数据查询
     *
     * @param map
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:user:selectAll")
    @GetMapping("select-all")
    public R getAll(@RequestParam Map<String, Object> map) {
        return R.ok(sysUserService.selectAll(map));
    }

    /**
     * 添加用户
     *
     * @param userBo
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:user:create")
    @PostMapping("create")
    public R create(@RequestBody UserBO userBo) {
        return R.ok(sysUserService.create(userBo));
    }


    /**
     * 查询用户信息
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:user:get")
    @GetMapping("get")
    public R get(@RequestParam Long id) {
        return R.ok(sysUserService.get(id));
    }

    /**
     * 修改用户
     *
     * @param userBO
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:user:update")
    @PostMapping("update")
    public R update(@RequestBody UserBO userBO) {
        return R.ok(sysUserService.modify(userBO));
    }

    /**
     * 删除用户
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:user:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(sysUserService.delete(id));
    }


}
