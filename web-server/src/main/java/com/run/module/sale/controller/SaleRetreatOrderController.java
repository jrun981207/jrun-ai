package com.run.module.sale.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sale.entity.BO.SaleOrderDiscernBo;
import com.run.module.sale.entity.SaleRetreatOrder;
import com.run.module.sale.service.ISaleRetreatOrderService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 退货订单 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-14
 */
@RestController
@RequestMapping("/sale/retreat-order/")
public class SaleRetreatOrderController {
    @Autowired
    private ISaleRetreatOrderService retreatOrderService;

    /**
     * 退货订单分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:retreatOrder:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(retreatOrderService.page(param));
    }


    /**
     * 添加退货订单
     *
     * @param retreatOrder
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:retreatOrder:create")
    @PostMapping("create")
    public R create(@RequestBody SaleRetreatOrder retreatOrder) {
        return R.ok(retreatOrderService.create(retreatOrder));
    }

    /**
     * 识别退货订单
     *
     * @param saleOrderDiscernBo
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:retreatOrder:discern")
    @PostMapping("discern")
    public R discern(@RequestBody SaleOrderDiscernBo saleOrderDiscernBo) {
        return R.ok(retreatOrderService.discern(saleOrderDiscernBo));
    }

    /**
     * 获取退货订单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:retreatOrder:info")
    @GetMapping("info/{id}")
    public R info(@PathVariable("id") Long id) {
        return R.ok(retreatOrderService.info(id));
    }


    /**
     * 更新退货订单
     *
     * @param retreatOrder
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:retreatOrder:update")
    @PostMapping("update")
    public R update(@RequestBody SaleRetreatOrder retreatOrder) {
        return R.ok(retreatOrderService.update(retreatOrder));
    }

    /**
     * 删除退货订单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:retreatOrder:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(retreatOrderService.delete(id));
    }

    /**
     * 确认退货订单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:retreatOrder:confirm")
    @GetMapping("confirm/{id}")
    public R confirm(@PathVariable("id") Long id) {
        return R.ok(retreatOrderService.confirm(id));
    }
}
