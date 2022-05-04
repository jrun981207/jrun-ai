package com.run.module.plan.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.exception.RunException;
import com.run.module.base.entity.BaseProduct;
import com.run.module.plan.entity.PlanInDepot;
import com.run.module.plan.entity.PlanInDepotLine;
import com.run.module.plan.mapper.PlanInDepotMapper;
import com.run.module.plan.service.IPlanInDepotLineService;
import com.run.module.plan.service.IPlanInDepotService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 入库 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Service
@Primary
public class PlanInDepotServiceImpl extends ServiceImpl<PlanInDepotMapper, PlanInDepot> implements IPlanInDepotService {
    @Autowired
    private IPlanInDepotLineService planInDepotLineService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<PlanInDepot> page(Map<String, Object> param) {
        LambdaQueryWrapper<PlanInDepot> lambda = new QueryWrapper<PlanInDepot>().lambda();
        IPage<PlanInDepot> page = this.page(new OPage<PlanInDepot>().getPage(param), lambda);
        return page;
    }

    /**
     * 添加
     *
     * @param inDepot
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public PlanInDepot create(PlanInDepot inDepot) {
        //保存数据
        this.save(inDepot);
        //保存明细数据
        List<PlanInDepotLine> planInDepotLineList = inDepot.getPlanInDepotLineList();
        planInDepotLineList.forEach(planInDepotList -> {
            planInDepotList.setInDepotId(inDepot.getId());

        });
        planInDepotLineService.saveBatch(planInDepotLineList);
        return inDepot;
    }

    @Override
    public PlanInDepot info(Long id) {
        PlanInDepot planInDepot = this.getById(id);
        planInDepot.setPlanInDepotLineList(planInDepotLineService.lambdaPlanInDepotList(id));
        return planInDepot;
    }

    /**
     * 更新
     *
     * @param inDepot
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public PlanInDepot update(PlanInDepot inDepot) {
        //保存数据
        this.updateById(inDepot);
        //更新明细数据
        planInDepotLineService.updatePlanInDepotLine(inDepot);
        return inDepot;
    }

    /**
     * 删除
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        return false;
    }
}
