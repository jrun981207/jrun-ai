package com.ose.module.sys.controller;

import com.ose.module.sys.bo.SysRoleBo;
import com.ose.module.sys.service.SysRoleService;
import com.ose.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

/**
 * <p>
 * 系统角色表 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-03-02
 */
@RestController
@RequestMapping("/sys/role/")
public class SysRoleController {
    @Autowired
    private SysRoleService sysRoleService;

    /**
     * 获取角色列表
     * @param params
     * @return
     */
    @GetMapping("list")
    public R roleList(@RequestParam HashMap<String, Object> params){
     return  R.ok(sysRoleService.getList(params));
    }

    /**
     * 获取所有角色
     * @param params
     * @return
     */
    @GetMapping("all-list")
    public R roleAllList(@RequestParam HashMap<String, Object> params){
     return  R.ok(sysRoleService.getAllList(params));
    }

    /**
     * 角色添加
     * @param sysRoleBo
     * @return
     */
    @PostMapping("save")
    public R saveRole(@RequestBody SysRoleBo sysRoleBo){
        return R.ok(sysRoleService.roleSave(sysRoleBo));
    }

    /**
     * 角色修改
     * @param sysRoleBo
     * @return
     */
    @PostMapping("update")
    public R updateRole(@RequestBody SysRoleBo sysRoleBo){
        return R.ok(sysRoleService.roleUpdate(sysRoleBo));
    }

    /**
     * 删除数据
     * @param id
     * @return
     */
    @GetMapping("del/{id}")
    public R deleteRole(@PathVariable("id") String id){
        return R.ok(sysRoleService.roleDelete(id));
    }

}
