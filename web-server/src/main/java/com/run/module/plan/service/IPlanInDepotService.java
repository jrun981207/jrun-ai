package com.run.module.plan.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.plan.entity.PlanInDepot;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * <p>
 * 入库 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
public interface IPlanInDepotService extends IService<PlanInDepot> {

    /**
     * 入库分页查询
     * @param param
     * @return
     */
    IPage<PlanInDepot> page(Map<String,Object> param);


    /**
     * 创建入库
     * @param inDepot
     * @return
     */
    PlanInDepot create(PlanInDepot inDepot);

    /**
     * 获取入库单
     * @param id
     * @return
     */
    PlanInDepot info(Long id);

    /**
     * 更新入库
     * @param inDepot
     * @return
     */
    PlanInDepot update(PlanInDepot inDepot);

    /**
     * 删除数据
     * @param id
     * @return
     */
    boolean delete(Long id);

    /**
     * 入库单确认
     * @param id
     * @return
     */
    boolean confirm(Long id);
}
