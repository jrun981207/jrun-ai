package com.run.module.base.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.run.module.base.entity.BasePlatformManage;
import com.run.module.base.entity.VO.PlatformReportExportVo;
import com.run.module.base.service.IBasePlatformManageService;
import com.run.module.sale.entity.VO.SaleOutOrderExport;
import com.run.module.sys.entity.BO.RoleBo;
import com.run.module.sys.service.ISysRoleService;
import com.run.utils.ExcelUtil;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.Map;

/**
 * <p>
 * 平台管理 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-02
 */
@RestController
@RequestMapping("/base/platform-manage/")
public class BasePlatformManageController {
    @Autowired
    private IBasePlatformManageService basePlatformManageService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:platformManage:page")
    @GetMapping("page")
    public R pagePlatform(@RequestParam Map<String, Object> param) {
        return R.ok(basePlatformManageService.page(param));
    }

    /**
     * 通过条件查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:platformManage:page")
    @GetMapping("platform-list")
    public R pagePlatformList(@RequestParam Map<String, Object> param) {
        return R.ok(basePlatformManageService.pagePlatformList(param));
    }

    /**
     * 树结构List
     *
     * @return
     */
    @SaCheckLogin
    @GetMapping("tree-list")
    public R getTreeList(@RequestParam Map<String, Object> param) {
        return R.ok(basePlatformManageService.allTreeList(param));
    }


    /**
     * 创建平台
     *
     * @param platformManage
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:platformManage:create")
    @PostMapping("create")
    public R create(@RequestBody BasePlatformManage platformManage) {
        return R.ok(basePlatformManageService.create(platformManage));
    }

    /**
     * 更新平台
     *
     * @param platformManage
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:platformManage:update")
    @PostMapping("update")
    public R update(@RequestBody BasePlatformManage platformManage) {
        return R.ok(basePlatformManageService.update(platformManage));
    }

    /**
     * 删除平台
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:platformManage:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(basePlatformManageService.delete(id));
    }


    /**
     * 平台管理报表
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:platformManage:platformReport")
    @GetMapping("platform-report")
    public R platformExport(@RequestParam Map<String, Object> param) {
        return R.ok(basePlatformManageService.platformExport(param));
    }

    /**
     * 平台管理报表导出
     *
     * @param response
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:platformManage:platformReportExport")
    @GetMapping("platform-report-export")
    public void platformReportExport(HttpServletResponse response, @RequestParam Map<String, Object> param) {
        ExcelUtil.PoiExcel(response, param, "平台数据报表", PlatformReportExportVo.class, (params, page) -> {
            //当前页数
            params.put("current", page);
            //查询数据
            return basePlatformManageService.platformExport(param);

        });
    }

}
