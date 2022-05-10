package com.run.module.sale.service;

import com.run.module.sale.entity.SaleOutOrder;
import com.run.module.sale.entity.SaleOutOrderLine;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.sale.entity.SaleSaleOrder;
import com.run.module.sale.entity.SaleSaleOrderLine;

import java.util.List;

/**
 * <p>
 * 出库单明细 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-09
 */
public interface ISaleOutOrderLineService extends IService<SaleOutOrderLine> {
    /**
     * 通过主表ID查询数据
     * @param saleOrderId
     * @return
     */
    List<SaleOutOrderLine> lambdaSaleOutLine(Long saleOrderId);

    /**
     * 修改明细数据
     * @param outOrder
     * @return
     */
    boolean updateSaleOutLine(SaleOutOrder outOrder);

    /**
     * 删除明细数据
     * @param saleOutId
     * @return
     */
    boolean deleteSaleOutLine(Long saleOutId);
}
