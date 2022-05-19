package com.run.module.sale.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.sale.entity.SaleChatTraffic;
import com.run.module.sale.service.ISaleChatTrafficService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 微信流量 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-19
 */
@RestController
@RequestMapping("/sale/chat-traffic/")
public class SaleChatTrafficController {
    @Autowired
    private ISaleChatTrafficService chatTrafficService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:chatTraffic:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(chatTrafficService.page(param));
    }


    /**
     * 添加平台流量
     *
     * @param chatTraffic
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:chatTraffic:create")
    @PostMapping("create")
    public R create(@RequestBody SaleChatTraffic chatTraffic) {
        return R.ok(chatTrafficService.create(chatTraffic));
    }

    /**
     * 更新平台流量
     *
     * @param chatTraffic
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:chatTraffic:update")
    @PostMapping("update")
    public R update(@RequestBody SaleChatTraffic chatTraffic) {
        return R.ok(chatTrafficService.update(chatTraffic));
    }

    /**
     * 删除平台流量
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("sale:chatTraffic:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(chatTrafficService.delete(id));
    }
}
