package com.run.module.plan.service;

import com.run.module.plan.entity.PlanInDepot;
import com.run.module.plan.entity.PlanInDepotLine;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.sound.sampled.Line;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 入库明细 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
public interface IPlanInDepotLineService extends IService<PlanInDepotLine> {

    List<PlanInDepotLine> lambdaPlanInDepotList(Long id);

    boolean updatePlanInDepotLine(PlanInDepot inDepot);

    boolean deletePlanInDepotLine(Long id );
}
