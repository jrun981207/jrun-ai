package com.run.module.sale.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sale.entity.SaleRepairOrder;
import com.run.module.sale.service.ISaleRepairOrderService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 补单 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-10
 */
@RestController
@RequestMapping("/sale/repair-order/")
public class SaleRepairOrderController {
    @Autowired
    private ISaleRepairOrderService saleRepairOrderService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:repair:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(saleRepairOrderService.page(param));
    }


    /**
     * 添加补单
     *
     * @param repairOrder
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:repair:create")
    @PostMapping("create")
    public R create(@RequestBody SaleRepairOrder repairOrder) {
        return R.ok(saleRepairOrderService.create(repairOrder));
    }

    /**
     * 更新补单
     *
     * @param repairOrder
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:repair:update")
    @PostMapping("update")
    public R update(@RequestBody SaleRepairOrder repairOrder) {
        return R.ok(saleRepairOrderService.update(repairOrder));
    }

    /**
     * 删除补单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:repair:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(saleRepairOrderService.delete(id));
    }

}
