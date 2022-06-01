package com.run.module.base.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.alibaba.excel.EasyExcel;
import com.run.module.base.entity.BaseProduct;
import com.run.module.base.entity.Import.ProductImport;
import com.run.module.base.service.IBaseProductService;
import com.run.utils.R;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 产品 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@RestController
@RequestMapping("/base/product/")
public class BaseProductController {
    @Autowired
    private IBaseProductService baseProductService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:product:page")
    @GetMapping("page")
    public R pageRoleList(@RequestParam Map<String, Object> param) {
        return R.ok(baseProductService.page(param));
    }


    /**
     * 创建产品
     *
     * @param product
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:product:create")
    @PostMapping("create")
    public R create(@RequestBody BaseProduct product) {
        return R.ok(baseProductService.create(product));
    }

    /**
     * 更新产品
     *
     * @param product
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:product:update")
    @PostMapping("update")
    public R update(@RequestBody BaseProduct product) {
        return R.ok(baseProductService.update(product));
    }

    /**
     * 删除产品
     *
     * @param id
     * @return
     */
    @SaCheckLogin
    @SaCheckPermission("base:product:delete")
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(baseProductService.delete(id));
    }

    @SneakyThrows
    @PostMapping("import")
    public R upload(@RequestParam MultipartFile file) {
        List<ProductImport> memberList = EasyExcel.read(file.getInputStream()).head(ProductImport.class).sheet().doReadSync();
        baseProductService.importProduct(memberList);
        return R.ok();
    }

}
