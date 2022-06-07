package com.run.module.sale.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.plan.entity.PlanInDepot;
import com.run.module.sale.entity.BO.SaleOrderDiscernBo;
import com.run.module.sale.entity.SaleSaleOrder;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * 销售订单 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-06
 */
public interface ISaleSaleOrderService extends IService<SaleSaleOrder> {
    /**
     * 销售分页查询
     * @param param
     * @return
     */
    IPage<SaleSaleOrder> page(Map<String,Object> param);

    /**
     * 销售主从分页查询
     * @param param
     * @return
     */
    IPage<HashMap<String,Object>> masterPage(Map<String,Object> param);


    /**
     * 创建销售单
     * @param saleOrder
     * @return
     */
    SaleSaleOrder create(SaleSaleOrder saleOrder);

    /**
     * 识别销售单
     * @param saleOrderDiscernBo
     * @return
     */
    SaleSaleOrder discern(SaleOrderDiscernBo saleOrderDiscernBo);

    /**
     * 获取销售单
     * @param id
     * @return
     */
    SaleSaleOrder info(Long id);

    /**
     * 更新销售单
     * @param saleOrder
     * @return
     */
    SaleSaleOrder update(SaleSaleOrder saleOrder);

    /**
     * 删除销售单
     * @param id
     * @return
     */
    boolean delete(Long id);


    /**
     * 提交销售单
     * @param id
     * @return
     */
    boolean submit(Long id);


    /**
     * 审核销售单
     * @param id
     * @return
     */
    boolean confirm(Long id);

}
