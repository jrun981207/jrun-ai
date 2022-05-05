package com.run.module.plan.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.plan.entity.PlanInDepot;
import com.run.module.plan.entity.PlanStock;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * <p>
 * 库存 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-05
 */
public interface IPlanStockService extends IService<PlanStock> {

    /**
     * 库存分页查询
     * @param param
     * @return
     */
    IPage<PlanStock> page(Map<String,Object> param);

    /**
     * 更新库存
     * @param stock
     * @return
     */
    PlanStock update(PlanStock stock);

}
