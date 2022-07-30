package com.run.module.base.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.base.entity.BaseExpenditure;
import com.run.module.base.entity.BaseProduct;
import com.run.module.base.service.IBaseExpenditureService;
import com.run.module.base.service.IBaseProductService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 支出 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-20
 */
@RestController
@RequestMapping("/base/expenditure/")
public class BaseExpenditureController {
    @Autowired
    private IBaseExpenditureService expenditureService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:expenditure:page")
    @GetMapping("page")
    public R pagEexpenditureList(@RequestParam Map<String, Object> param) {
        return R.ok(expenditureService.page(param));
    }


    /**
     * 创建支出
     *
     * @param expenditure
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:expenditure:create")
    @PostMapping("create")
    public R create(@RequestBody BaseExpenditure expenditure) {
        return R.ok(expenditureService.create(expenditure));
    }

    /**
     * 更新支出
     *
     * @param expenditure
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:expenditure:update")
    @PostMapping("update")
    public R update(@RequestBody BaseExpenditure expenditure) {
        return R.ok(expenditureService.update(expenditure));
    }

    /**
     * 删除支出
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:expenditure:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(expenditureService.delete(id));
    }

}
