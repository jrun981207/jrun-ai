package com.run.module.plan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.run.module.plan.entity.PlanInDepot;
import com.run.module.plan.entity.PlanInDepotLine;
import com.run.module.plan.mapper.PlanInDepotLineMapper;
import com.run.module.plan.service.IPlanInDepotLineService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 入库明细 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Service
@Primary
public class PlanInDepotLineServiceImpl extends ServiceImpl<PlanInDepotLineMapper, PlanInDepotLine> implements IPlanInDepotLineService {

    @Override
    public List<PlanInDepotLine> lambdaPlanInDepotList(Long id) {
        return this.list(new QueryWrapper<PlanInDepotLine>().lambda().eq(PlanInDepotLine::getInDepotId, id));
    }

    @Override
    public boolean updatePlanInDepotLine(PlanInDepot inDepot) {
        //删除明细数据
        this.remove(new QueryWrapper<PlanInDepotLine>().lambda().eq(PlanInDepotLine::getInDepotId, inDepot.getId()));
        //保存明细数据
        List<PlanInDepotLine> planInDepotLineList = inDepot.getPlanInDepotLineList();
        for (PlanInDepotLine planInDepotList : planInDepotLineList) {
            planInDepotList.setInDepotId(inDepot.getId());
            this.save(planInDepotList);
        }
        return true;
    }

    /**
     * 删除明细数据
     * @param id
     * @return
     */
    @Override
    public boolean deletePlanInDepotLine(Long id) {
        this.remove(new QueryWrapper<PlanInDepotLine>().lambda().eq(PlanInDepotLine::getInDepotId,id));
        return true;
    }
}
