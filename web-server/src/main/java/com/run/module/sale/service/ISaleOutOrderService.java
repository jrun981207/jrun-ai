package com.run.module.sale.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.sale.entity.BO.SaleOrderDiscernBo;
import com.run.module.sale.entity.SaleOutOrder;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.sale.entity.SaleSaleOrder;

import java.util.Map;

/**
 * <p>
 * 出库单 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-09
 */
public interface ISaleOutOrderService extends IService<SaleOutOrder> {
    /**
     * 出库单分页查询
     *
     * @param param
     * @return
     */
    IPage<SaleOutOrder> page(Map<String, Object> param);


    /**
     * 创建出库单
     *
     * @param outOrder
     * @return
     */
    SaleOutOrder create(SaleOutOrder outOrder);


    /**
     * 获取出库单
     *
     * @param id
     * @return
     */
    SaleOutOrder info(Long id);

    /**
     * 更新出库单
     *
     * @param outOrder
     * @return
     */
    SaleOutOrder update(SaleOutOrder outOrder);

    /**
     * 更新出库单
     *
     * @param outOrder
     * @return
     */
    SaleOutOrder saleUpdateOut(SaleOutOrder outOrder);

    /**
     * 销售订单删除出库单
     *
     * @param saleOrderId
     * @return
     */
    boolean saleDeleteOut(Long saleOrderId);

    /**
     * 确认出库单
     *
     * @param id
     * @return
     */
    boolean confirm(Long id);

    /**
     * 删除出库单
     *
     * @param id
     * @return
     */
    boolean delete(Long id);
}
