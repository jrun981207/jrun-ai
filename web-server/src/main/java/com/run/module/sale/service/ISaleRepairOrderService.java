package com.run.module.sale.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.base.entity.BaseCustomer;
import com.run.module.sale.entity.SaleRepairOrder;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * <p>
 * 补单 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-10
 */
public interface ISaleRepairOrderService extends IService<SaleRepairOrder> {
    /**
     * 补单分页查询
     *
     * @param param
     * @return
     */
    IPage<SaleRepairOrder> page(Map<String, Object> param);


    /**
     * 创建补单
     *
     * @param repairOrder
     * @return
     */
    SaleRepairOrder create(SaleRepairOrder repairOrder);

    /**
     * 更新补单
     *
     * @param repairOrder
     * @return
     */
    SaleRepairOrder update(SaleRepairOrder repairOrder);

    /**
     * 删除数据
     *
     * @param id
     * @return
     */
    boolean delete(Long id);
}
