package com.run.module.sale.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sale.entity.BO.SaleOrderDiscernBo;
import com.run.module.sale.entity.SaleSaleOrder;
import com.run.module.sale.service.ISaleSaleOrderService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 销售订单 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-06
 */
@RestController
@RequestMapping("/sale/sale-order/")
public class SaleSaleOrderController {
    @Autowired
    private ISaleSaleOrderService saleSaleOrderService;

    /**
     * 销售订单分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:saleOrder:page")
    @GetMapping("page")
    public R pageSalePage(@RequestParam Map<String, Object> param) {
        return R.ok(saleSaleOrderService.page(param));
    }

    /**
     * 销售订单主从分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:saleOrder:masterPage")
    @GetMapping("master-page")
    public R pageSaleMasterPage(@RequestParam Map<String, Object> param) {
        return R.ok(saleSaleOrderService.masterPage(param));
    }


    /**
     * 添加销售订单
     *
     * @param saleOrder
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:saleOrder:create")
    @PostMapping("create")
    public R create(@RequestBody SaleSaleOrder saleOrder) {
        return R.ok(saleSaleOrderService.create(saleOrder));
    }

    /**
     * 识别销售订单
     *
     * @param saleOrderDiscernBo
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:saleOrder:discern")
    @PostMapping("discern")
    public R discern(@RequestBody SaleOrderDiscernBo saleOrderDiscernBo) {
        return R.ok(saleSaleOrderService.discern(saleOrderDiscernBo));
    }

    /**
     * 获取销售订单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:saleOrder:info")
    @GetMapping("info/{id}")
    public R info(@PathVariable("id") Long id) {
        return R.ok(saleSaleOrderService.info(id));
    }


    /**
     * 更新销售订单
     *
     * @param saleOrder
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:saleOrder:update")
    @PostMapping("update")
    public R update(@RequestBody SaleSaleOrder saleOrder) {
        return R.ok(saleSaleOrderService.update(saleOrder));
    }

    /**
     * 删除销售订单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:saleOrder:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(saleSaleOrderService.delete(id));
    }

    /**
     * 提交销售订单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:saleOrder:submit")
    @GetMapping("submit/{id}")
    public R submit(@PathVariable("id") Long id) {
        return R.ok(saleSaleOrderService.submit(id));
    }

    /**
     * 审核销售订单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:saleOrder:confirm")
    @GetMapping("confirm/{id}")
    public R confirm(@PathVariable("id") Long id) {
        return R.ok(saleSaleOrderService.confirm(id));
    }

}
