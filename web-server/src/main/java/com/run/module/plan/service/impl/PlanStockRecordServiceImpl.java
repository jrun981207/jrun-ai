package com.run.module.plan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.exception.RunException;
import com.run.module.plan.entity.PlanStock;
import com.run.module.plan.entity.PlanStockRecord;
import com.run.module.plan.mapper.PlanStockRecordMapper;
import com.run.module.plan.service.IPlanStockRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.plan.service.IPlanStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 库存记录 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-05
 */
@Service
@Primary
public class PlanStockRecordServiceImpl extends ServiceImpl<PlanStockRecordMapper, PlanStockRecord> implements IPlanStockRecordService {

    @Autowired
    private IPlanStockService planStockService;

    /**
     * 添加库存
     *
     * @param stockRecord
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean addStock(PlanStockRecord stockRecord) {
        //通过产品编码查询库存
        LambdaQueryWrapper<PlanStock> stockLambda = new QueryWrapper<PlanStock>().lambda();
        stockLambda.eq(PlanStock::getProductCode, stockRecord.getProductCode());
        List<PlanStock> stockList = planStockService.list(stockLambda);
        if (CollectionUtils.isNotEmpty(stockList)) {
            PlanStock planStock = stockList.get(0);
            //库存总量
            planStock.setTotalStockNum(planStock.getTotalStockNum().add(stockRecord.getStockNum()));
            //库存量
            planStock.setStockNum(planStock.getStockNum().add(stockRecord.getStockNum()));
            //库存可用量
            planStock.setUsableStockNum(planStock.getUsableStockNum().add(stockRecord.getStockNum()));
            //总成本
            planStock.setFinalCost(planStock.getFinalCost().add(stockRecord.getFinalCost()));
            //成本价
            planStock.setCostPrice(stockRecord.getCostPrice());
            //增加时间
            planStock.setAddDate(new Date());
            //更新主表
            planStockService.updateById(planStock);
            //插入库存记录
            stockRecord.setPlanStockId(planStock.getId());
            this.save(stockRecord);
        } else {
            PlanStock planStock = new PlanStock();
            planStock.setProductId(stockRecord.getProductId());
            planStock.setProductCode(stockRecord.getProductCode());
            planStock.setProductName(stockRecord.getProductName());
            planStock.setUnit(stockRecord.getUnit());
            planStock.setSpecs(stockRecord.getSpecs());
            planStock.setAddDate(new Date());
            //库存总量
            planStock.setTotalStockNum(stockRecord.getStockNum());
            //库存量
            planStock.setStockNum(stockRecord.getStockNum());
            //库存可用量
            planStock.setUsableStockNum(stockRecord.getStockNum());
            //总成本
            planStock.setFinalCost(stockRecord.getFinalCost());
            //库存成本
            planStock.setCostPrice(stockRecord.getCostPrice());
            //插入数据
            planStockService.save(planStock);

            //插入库存记录
            stockRecord.setPlanStockId(planStock.getId());
            this.save(stockRecord);
        }
        return false;
    }

    /**
     * 扣减库存
     *
     * @param stockRecord
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean subtract(PlanStockRecord stockRecord) {
        //修改库存
        PlanStock planStock = planStockService.getById(stockRecord.getPlanStockId());
        //库存量
        planStock.setStockNum(planStock.getStockNum().subtract(stockRecord.getStockNum()));
        //库存可用量
        planStock.setUsableStockNum(planStock.getUsableStockNum().subtract(stockRecord.getStockNum()));
        //更新库存
        planStockService.updateById(planStock);
        //添加库存记录
        this.save(stockRecord);
        return false;
    }
}
