package com.run.module.sale.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sale.entity.SalePlatformTraffic;
import com.run.module.sale.entity.SaleRepairOrder;
import com.run.module.sale.service.ISalePlatformTrafficService;
import com.run.module.sale.service.ISaleRepairOrderService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 平台流量 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-12
 */
@RestController
@RequestMapping("/sale/platform-traffic/")
public class SalePlatformTrafficController {
    
    @Autowired
    private ISalePlatformTrafficService platformTrafficService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:platformTraffic:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(platformTrafficService.page(param));
    }


    /**
     * 添加平台流量
     *
     * @param platformTraffic
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:platformTraffic:create")
    @PostMapping("create")
    public R create(@RequestBody SalePlatformTraffic platformTraffic) {
        return R.ok(platformTrafficService.create(platformTraffic));
    }

    /**
     * 更新平台流量
     *
     * @param platformTraffic
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:platformTraffic:update")
    @PostMapping("update")
    public R update(@RequestBody SalePlatformTraffic platformTraffic) {
        return R.ok(platformTrafficService.update(platformTraffic));
    }

    /**
     * 删除平台流量
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:platformTraffic:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(platformTrafficService.delete(id));
    }


}
