package com.run.module.plan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.exception.RunException;
import com.run.module.enums.common.StatEnum;
import com.run.module.plan.entity.PlanInDepot;
import com.run.module.plan.entity.PlanInDepotLine;
import com.run.module.plan.entity.PlanStockRecord;
import com.run.module.plan.mapper.PlanInDepotMapper;
import com.run.module.plan.service.IPlanInDepotLineService;
import com.run.module.plan.service.IPlanInDepotService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.plan.service.IPlanStockRecordService;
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
    @Autowired
    private IPlanStockRecordService planStockRecordService;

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
        this.removeById(id);
        return true;
    }

    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean confirm(Long id) {
        PlanInDepot planInDepot = this.getById(id);
        //校验数据
        confirmVerify(planInDepot);
        planInDepot.setStat(StatEnum.FIVE.getCode());
        //写库存
        List<PlanInDepotLine> planInDepotLines = planInDepotLineService.lambdaPlanInDepotList(id);
        for (PlanInDepotLine planInDepotLine : planInDepotLines) {
            PlanStockRecord planStockRecord = new PlanStockRecord();
            planStockRecord.setProductId(planInDepotLine.getProductId());
            planStockRecord.setProductCode(planInDepotLine.getProductCode());
            planStockRecord.setProductName(planInDepotLine.getProductName());
            planStockRecord.setUnit(planInDepotLine.getUnit());
            planStockRecord.setSpecs(planInDepotLine.getSpecs());
            planStockRecord.setStockNum(planInDepotLine.getInDepotNum());
            planStockRecord.setCostPrice(planInDepotLine.getCostPrice());
            planStockRecord.setOrderId(planInDepot.getId());
            planStockRecord.setOrderNo(planInDepot.getInDepotNo());
            planStockRecord.setOrderLineId(planInDepotLine.getId());
            //添加库存量
            planStockRecordService.addStock(planStockRecord);
        }
        this.updateById(planInDepot);
        return true;
    }

    /************************************************* 确认验证 *************************************************/

    private boolean confirmVerify(PlanInDepot inDepot){
        //判断当前单据是否有被删除
        if(inDepot == null){
            throw new RunException(String.format("当前单据已被删除"));
        }
        //判断当前单据状态是否为制单状态，为制单状态才可确认
        if(!StatEnum.ONE.getCode().equals(inDepot.getStat())){
            throw new RunException(String.format("当前入库单不为制单状态，不可确认"));
        }
        return true;
    }
}
