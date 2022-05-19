package com.run.module.sale.service;

import com.run.module.sale.entity.SaleRetreatOrder;
import com.run.module.sale.entity.SaleRetreatOrderLine;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 退货订单明细 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-14
 */
public interface ISaleRetreatOrderLineService extends IService<SaleRetreatOrderLine> {

    /**
     * 保存退货明细数据
     *
     * @param retreatOrder
     * @return
     */
    SaleRetreatOrder createRetreatOrderLine(SaleRetreatOrder retreatOrder);

    /**
     * 通过主表获取明细数据
     *
     * @param id
     * @return
     */
    List<SaleRetreatOrderLine> lambdaRetreatOrderLine(Long id);

    /**
     * 修改退货明细数据
     *
     * @param retreatOrder
     * @return
     */
    SaleRetreatOrder updateRetreatOrderLine(SaleRetreatOrder retreatOrder);

    /**
     * 删除明细数据
     * @param id
     * @return
     */
    boolean deleteRetreatOrderLine(Long id);
}
