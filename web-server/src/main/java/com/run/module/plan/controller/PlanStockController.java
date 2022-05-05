package com.run.module.plan.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.plan.entity.PlanInDepot;
import com.run.module.plan.entity.PlanStock;
import com.run.module.plan.service.IPlanInDepotService;
import com.run.module.plan.service.IPlanStockService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 库存 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-05
 */
@RestController
@RequestMapping("/plan/stock")
public class PlanStockController {
    @Autowired
    private IPlanStockService planStockService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("plan:stock:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(planStockService.page(param));
    }

    /**
     * 更新库存
     *
     * @param stock
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("plan:stock:update")
    @PostMapping("update")
    public R update(@RequestBody PlanStock stock) {
        return R.ok(planStockService.update(stock));
    }

}
