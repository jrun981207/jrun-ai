package com.run.module.sys.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sys.entity.BO.RoleBo;
import com.run.module.sys.service.ISysRoleService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 系统角色表 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-03-21
 */
@RestController
@RequestMapping("/sys/role")
public class SysRoleController {
    @Autowired
    private ISysRoleService sysRoleService;

    /**
     * 分页查询
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:role:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String,Object> param){
        return R.ok(sysRoleService.page(param));
    }

    /**
     * 查询所有角色
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:role:allList")
    @GetMapping("all-list")
    public R allList(@RequestParam Map<String,Object> param){
        return R.ok(sysRoleService.allList(param));
    }

    /**
     * 创建角色
     * @param roleBo
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:role:create")
    @PostMapping("create")
    public R create(@RequestBody RoleBo roleBo){
        return R.ok(sysRoleService.create(roleBo));
    }

    /**
     * 更新角色
     * @param roleBo
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:role:update")
    @PostMapping("update")
    public R update(@RequestBody RoleBo roleBo){
        return R.ok(sysRoleService.update(roleBo));
    }

    /**
     * 删除角色
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sys:role:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id){
        return R.ok(sysRoleService.delete(id));
    }

}
