package com.run.module.base.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.base.entity.BaseSupplier;
import com.run.module.base.service.IBaseSupplierService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 供应商 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-19
 */
@RestController
@RequestMapping("/base/supplier/")
public class BaseSupplierController {
    @Autowired
    private IBaseSupplierService supplierService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:supplier:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(supplierService.page(param));
    }


    /**
     * 创建供应商
     *
     * @param supplier
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:supplier:create")
    @PostMapping("create")
    public R create(@RequestBody BaseSupplier supplier) {
        return R.ok(supplierService.create(supplier));
    }

    /**
     * 更新供应商
     *
     * @param supplier
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:supplier:update")
    @PostMapping("update")
    public R update(@RequestBody BaseSupplier supplier) {
        return R.ok(supplierService.update(supplier));
    }

    /**
     * 删除供应商
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:supplier:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(supplierService.delete(id));
    }
}
