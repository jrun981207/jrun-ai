package com.run.module.sys.controller;

import com.run.module.sys.entity.SysUser;
import com.run.module.sys.service.ISysRoleService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String,Object> param){
        return R.ok(sysRoleService.page(param));
    }

}
