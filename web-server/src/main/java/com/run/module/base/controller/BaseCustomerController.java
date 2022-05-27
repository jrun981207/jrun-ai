package com.run.module.base.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.base.entity.BaseCustomer;
import com.run.module.base.entity.BaseProduct;
import com.run.module.base.service.IBaseCustomerService;
import com.run.module.base.service.IBaseProductService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 客户 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@RestController
@RequestMapping("/base/customer/")
public class BaseCustomerController {
    @Autowired
    private IBaseCustomerService baseCustomerService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:customer:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(baseCustomerService.page(param));
    }


    /**
     * 创建产品
     *
     * @param customer
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:customer:create")
    @PostMapping("create")
    public R create(@RequestBody BaseCustomer customer) {
        return R.ok(baseCustomerService.create(customer));
    }

    /**
     * 更新产品
     *
     * @param customer
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:customer:update")
    @PostMapping("update")
    public R update(@RequestBody BaseCustomer customer) {
        return R.ok(baseCustomerService.update(customer));
    }

    /**
     * 删除产品
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:customer:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(baseCustomerService.delete(id));
    }


    /**
     * 客户报表
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:customer:report")
    @GetMapping("report")
    public R pageCustomerReport(@RequestParam Map<String, Object> param) {
        return R.ok(baseCustomerService.pageCustomerReport(param));
    }

    /**
     * 客户报表
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:customer:report")
    @GetMapping("customer-order-report")
    public R pageCustomerOrderReport(@RequestParam Map<String, Object> param) {
        return R.ok(baseCustomerService.pageCustomerOrderReport(param));
    }

    /**
     * 客户订单明细报表
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:customer:report")
    @GetMapping("customer-order-line-report")
    public R pageCustomerOrderLineReport(@RequestParam Map<String, Object> param) {
        return R.ok(baseCustomerService.pageCustomerOrderListReport(param));
    }
}
