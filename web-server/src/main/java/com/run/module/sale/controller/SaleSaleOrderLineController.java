package com.run.module.sale.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sale.service.ISaleSaleOrderLineService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * <p>
 * 销售订单明细 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-06
 */
@RestController
@RequestMapping("/sale/sale-order-line/")
public class SaleSaleOrderLineController {
    @Autowired
    private ISaleSaleOrderLineService saleOrderLineService;
    /**
     * 销售订单分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:saleOrderList:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(saleOrderLineService.listPage(param));
    }

}
