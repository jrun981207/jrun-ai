package com.run.module.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.base.entity.BaseCustomer;
import com.run.module.base.entity.BaseSupplier;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * <p>
 * 供应商 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-19
 */
public interface IBaseSupplierService extends IService<BaseSupplier> {
    /**
     * 客户管理分页查询
     * @param param
     * @return
     */
    IPage<BaseSupplier> page(Map<String,Object> param);


    /**
     * 创建客户管理
     * @param supplier
     * @return
     */
    BaseSupplier create(BaseSupplier supplier);

    /**
     * 更新客户管理
     * @param supplier
     * @return
     */
    BaseSupplier update(BaseSupplier supplier);

    /**
     * 删除数据
     * @param id
     * @return
     */
    boolean delete(Long id);
}
