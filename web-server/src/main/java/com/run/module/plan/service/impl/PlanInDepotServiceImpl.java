package com.run.module.plan.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.exception.RunException;
import com.run.module.base.entity.BaseSupplier;
import com.run.module.enums.common.StatEnum;
import com.run.module.plan.entity.PlanInDepot;
import com.run.module.plan.entity.PlanInDepotLine;
import com.run.module.plan.entity.PlanStockRecord;
import com.run.module.plan.mapper.PlanInDepotMapper;
import com.run.module.plan.service.IPlanInDepotLineService;
import com.run.module.plan.service.IPlanInDepotService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.plan.service.IPlanStockRecordService;
import com.run.module.sys.service.ISysBillNoService;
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
    @Autowired
    private ISysBillNoService sysBillNoService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<PlanInDepot> page(Map<String, Object> param) {
        LambdaQueryWrapper<PlanInDepot> lambda = new QueryWrapper<PlanInDepot>().lambda();
        //入库单号
        lambda.like(!StrUtil.isEmptyIfStr(param.get("inDepotNo")),PlanInDepot::getInDepotNo,param.get("inDepotNo").toString().trim());
        //状态
        lambda.eq(!StrUtil.isEmptyIfStr(param.get("stat")),PlanInDepot::getStat,param.get("stat"));
        lambda.orderByDesc(PlanInDepot::getId);
        IPage<PlanInDepot> page = this.page(new OPage<PlanInDepot>().getPage(param), lambda);
        return page;
    }

    /**
     * 添加入库单
     *
     * @param inDepot
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public PlanInDepot create(PlanInDepot inDepot) {
        //校验数据
        createVerify(inDepot);
        //设置入库单号
        inDepot.setInDepotNo(sysBillNoService.getCode(PlanInDepot.class));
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

    /**
     * 获取入库单
     * @param id
     * @return
     */
    @Override
    public PlanInDepot info(Long id) {
        PlanInDepot planInDepot = this.getById(id);
        if(planInDepot == null){
            throw  new RunException(String.format("当前订单已被其他用户删除"));
        }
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
        //验证数据
        updateVerify(inDepot);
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
        //校验数据
        deleteVerify(id);
        //删除数据
        this.removeById(id);
        //删除明细数据
        planInDepotLineService.deletePlanInDepotLine(id);
        return true;
    }

    /**
     * 确认入库单
     * @param id
     * @return
     */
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
            planStockRecord.setSupplierId(planInDepot.getSupplierId());
            planStockRecord.setSupplierCode(planInDepot.getSupplierCode());
            planStockRecord.setSupplierName(planInDepot.getSupplierName());
            planStockRecord.setProductId(planInDepotLine.getProductId());
            planStockRecord.setProductCode(planInDepotLine.getProductCode());
            planStockRecord.setProductName(planInDepotLine.getProductName());
            planStockRecord.setUnit(planInDepotLine.getUnit());
            planStockRecord.setSpecs(planInDepotLine.getSpecs());
            planStockRecord.setStockNum(planInDepotLine.getInDepotNum());
            planStockRecord.setFinalCost(planInDepotLine.getFinalCost());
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

    /************************************************* 私有方法 *************************************************/

    /**
     * 添加验证
     * @return
     */
    private boolean createVerify(PlanInDepot inDepot){
        //判断日期是否为空
        if(inDepot.getInDepotDate() == null){
            throw new RunException(String.format("日期不能为空"));
        }
        //判断明细是否为空
        List<PlanInDepotLine> planInDepotLineList = inDepot.getPlanInDepotLineList();
        if(CollectionUtils.isNotEmpty(planInDepotLineList)){
            for (PlanInDepotLine planInDepotLine : planInDepotLineList) {
                //判断明细数量是否为空
                if(planInDepotLine.getInDepotNum() == null){
                    throw new RunException(String.format("明细数量不能为空"));
                }
            }
        } else {
            throw new RunException(String.format("明细不能为空"));
        }
        return  true;
    }

    /**
     * 更新验证
     * @return
     */
    private boolean updateVerify(PlanInDepot inDepot){
        PlanInDepot planInDepot = this.getById(inDepot.getId());
        //判断数据是否已被删除
        if(planInDepot == null){
            throw new RunException(String.format("当前入库单已被其他用户删除"));
        }
        //判断单据是否已被确认
        if(!StatEnum.ONE.getCode().equals(planInDepot.getStat())){
            throw new RunException(String.format("当前入库单已被其他用户确认，不可再进行修改"));
        }
        //判断日期是否为空
        if(inDepot.getInDepotDate() == null){
            throw new RunException(String.format("日期不能为空"));
        }
        //判断明细是否为空
        List<PlanInDepotLine> planInDepotLineList = inDepot.getPlanInDepotLineList();
        if(CollectionUtils.isNotEmpty(planInDepotLineList)){
            for (PlanInDepotLine planInDepotLine : planInDepotLineList) {
                //判断明细数量是否为空
                if(planInDepotLine.getInDepotNum() == null){
                    throw new RunException(String.format("明细数量不能为空"));
                }
            }
        } else {
            throw new RunException(String.format("明细不能为空"));
        }
        return  true;
    }

    /**
     * 确认验证
     * @param inDepot
     * @return
     */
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

    /**
     * 删除验证
     * @return
     */
    private boolean deleteVerify(Long id){
        //判断当前单据是否已被删除
        PlanInDepot inDepot = this.getById(id);
        if(inDepot == null){
            throw new RunException(String.format("当前订单已补其他用户删除"));
        }
        //判断状态是否为制单状态
        if(!StatEnum.ONE.getCode().equals(inDepot.getStat())){
           throw new RunException(String.format("入库单[%s]不为制单状态，不可删除",inDepot.getInDepotNo()));
        }
        return  true;
    }

}
