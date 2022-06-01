package com.run.module.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.base.entity.BasePlatformManage;
import com.run.module.base.entity.BaseProduct;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.base.entity.Import.ProductImport;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 产品 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
public interface IBaseProductService extends IService<BaseProduct> {
    /**
     * 产品管理分页查询
     * @param param
     * @return
     */
    IPage<BaseProduct> page(Map<String,Object> param);


    /**
     * 创建产品管理
     * @param product
     * @return
     */
    BaseProduct create(BaseProduct product);

    /**
     * 更新产品管理
     * @param product
     * @return
     */
    BaseProduct update(BaseProduct product);

    /**
     * 删除数据
     * @param id
     * @return
     */
    boolean delete(Long id);

    /**
     * 产品导入
     * @return
     */
    boolean importProduct(List<ProductImport> productImportList);

}
