package com.run.module.sale.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sale.entity.SaleOutOrder;
import com.run.module.sale.entity.VO.SaleOutOrderExport;
import com.run.module.sale.service.ISaleOutOrderService;
import com.run.utils.R;
import com.run.utils.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.Map;

/**
 * <p>
 * 出库单 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-09
 */
@RestController
@RequestMapping("/sale/out-order/")
public class SaleOutOrderController {
    @Autowired
    private ISaleOutOrderService saleOutOrderService;

    /**
     * 出库单分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:outOrder:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(saleOutOrderService.page(param));
    }


    /**
     * 添加出库单
     *
     * @param outOrder
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:outOrder:create")
    @PostMapping("create")
    public R create(@RequestBody SaleOutOrder outOrder) {
        return R.ok(saleOutOrderService.create(outOrder));
    }

    /**
     * 获取出库单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:outOrder:info")
    @GetMapping("info/{id}")
    public R info(@PathVariable("id") Long id) {
        return R.ok(saleOutOrderService.info(id));
    }


    /**
     * 更新出库单
     *
     * @param outOrder
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:outOrder:update")
    @PostMapping("update")
    public R update(@RequestBody SaleOutOrder outOrder) {
        return R.ok(saleOutOrderService.update(outOrder));
    }

    /**
     * 确认出库单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:outOrder:confirm")
    @GetMapping("confirm/{id}")
    public R confirm(@PathVariable("id") Long id) {
        return R.ok(saleOutOrderService.confirm(id));
    }

    /**
     * 删除出库单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:outOrder:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(saleOutOrderService.delete(id));
    }

    /**
     * 导出出库单
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:outOrder:export")
    @GetMapping("export")
    public void export(HttpServletResponse response, @RequestParam Map<String, Object> param) {
        ExcelUtil.PoiExcel(response,param,"出库单", SaleOutOrderExport.class,(params, page) -> {
            //当前页数
            params.put("current", page);
            //查询数据
            return saleOutOrderService.page(param);

        });
    }
}
