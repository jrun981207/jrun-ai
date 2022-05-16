package com.run.module.sale.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.sale.entity.BO.SaleOrderDiscernBo;
import com.run.module.sale.entity.SaleRetreatOrder;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.sale.entity.SaleSaleOrder;

import java.util.Map;

/**
 * <p>
 * 退货订单 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-14
 */
public interface ISaleRetreatOrderService extends IService<SaleRetreatOrder> {
    /**
     * 销售分页查询
     * @param param
     * @return
     */
    IPage<SaleRetreatOrder> page(Map<String,Object> param);


    /**
     * 创建销售单
     * @param retreatOrder
     * @return
     */
    SaleRetreatOrder create(SaleRetreatOrder retreatOrder);

    /**
     * 识别销售单
     * @param saleOrderDiscernBo
     * @return
     */
    SaleRetreatOrder discern(SaleOrderDiscernBo saleOrderDiscernBo);

    /**
     * 获取销售单
     * @param id
     * @return
     */
    SaleRetreatOrder info(Long id);

    /**
     * 更新销售单
     * @param retreatOrder
     * @return
     */
    SaleRetreatOrder update(SaleRetreatOrder retreatOrder);

    /**
     * 删除销售单
     * @param id
     * @return
     */
    boolean delete(Long id);
}
