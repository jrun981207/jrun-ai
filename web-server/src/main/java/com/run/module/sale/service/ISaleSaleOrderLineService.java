package com.run.module.sale.service;

import com.run.module.sale.entity.SaleSaleOrder;
import com.run.module.sale.entity.SaleSaleOrderLine;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 销售订单明细 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-06
 */
public interface ISaleSaleOrderLineService extends IService<SaleSaleOrderLine> {
    /**
     * 通过主表ID查询数据
     * @param saleOrderId
     * @return
     */
   List<SaleSaleOrderLine> lambdaSaleOrderLine(Long saleOrderId);

    /**
     * 修改明细数据
     * @param saleOrder
     * @return
     */
    boolean updateSaleOrderLine(SaleSaleOrder saleOrder);

    /**
     * 删除明细数据
     * @param saleOrderId
     * @return
     */
    boolean deleteSaleOrderLine(Long saleOrderId);
}
