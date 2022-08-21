package com.run.module.sys.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sys.entity.BO.RoleBo;
import com.run.module.sys.entity.SysPrintTemplate;
import com.run.module.sys.service.ISysPrintTemplateService;
import com.run.module.sys.service.ISysRoleService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 打印模板 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-08-20
 */
@RestController
@RequestMapping("/sys/printTemplate")
public class SysPrintTemplateController {
    @Autowired
    private ISysPrintTemplateService sysPrintTemplateService;

    /**
     * 分页查询
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:printTemplate:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String,Object> param){
        return R.ok(sysPrintTemplateService.page(param));
    }


    /**
     * 创建角色
     * @param printTemplate
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:printTemplate:create")
    @PostMapping("create")
    public R create(@RequestBody SysPrintTemplate printTemplate){
        return R.ok(sysPrintTemplateService.create(printTemplate));
    }

    /**
     * 获取打印模板
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:printTemplate:info")
    @GetMapping("info/{id}")
    public R info(@PathVariable("id") Long id) {
        return R.ok(sysPrintTemplateService.info(id));
    }

    /**
     * 更新角色
     * @param printTemplate
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:printTemplate:update")
    @PostMapping("update")
    public R update(@RequestBody SysPrintTemplate printTemplate){
        return R.ok(sysPrintTemplateService.update(printTemplate));
    }

    /**
     * 删除角色
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:printTemplate:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id){
        return R.ok(sysPrintTemplateService.delete(id));
    }

}
