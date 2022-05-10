package com.run.module.plan.service;

import com.run.module.plan.entity.PlanStockRecord;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 库存记录 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-05
 */
public interface IPlanStockRecordService extends IService<PlanStockRecord> {

    /**
     * 添加库存
     */
    boolean addStock(PlanStockRecord stockRecord);

    /**
     * 减少库存
     * @param stockRecord
     * @return
     */
    boolean subtract(PlanStockRecord stockRecord);
}
