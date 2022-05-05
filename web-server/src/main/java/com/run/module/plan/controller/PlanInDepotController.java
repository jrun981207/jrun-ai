package com.run.module.plan.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.base.entity.BaseCustomer;
import com.run.module.base.service.IBaseCustomerService;
import com.run.module.plan.entity.PlanInDepot;
import com.run.module.plan.service.IPlanInDepotService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 入库 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@RestController
@RequestMapping("/plan/in-depot/")
public class PlanInDepotController {
    @Autowired
    private IPlanInDepotService planInDepotService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("plan:inDepot:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(planInDepotService.page(param));
    }


    /**
     * 创建产品
     *
     * @param inDepot
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("plan:inDepot:create")
    @PostMapping("create")
    public R create(@RequestBody PlanInDepot inDepot) {
        return R.ok(planInDepotService.create(inDepot));
    }

    /**
     * 获取入库单
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("plan:inDepot:info")
    @GetMapping("info/{id}")
    public R info(@PathVariable("id") Long id) {
        return R.ok(planInDepotService.info(id));
    }


    /**
     * 更新产品
     *
     * @param inDepot
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("plan:inDepot:update")
    @PostMapping("update")
    public R update(@RequestBody PlanInDepot inDepot) {
        return R.ok(planInDepotService.update(inDepot));
    }

    /**
     * 删除产品
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("plan:inDepot:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(planInDepotService.delete(id));
    }

    /**
     * 入库单确认
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("plan:inDepot:confirm")
    @GetMapping("confirm/{id}")
    public R confirm(@PathVariable("id") Long id) {
        return R.ok(planInDepotService.confirm(id));
    }
}
