package com.run.module.sale.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.exception.RunException;
import com.run.module.enums.common.StatEnum;
import com.run.module.plan.entity.PlanStock;
import com.run.module.plan.entity.PlanStockRecord;
import com.run.module.plan.service.IPlanStockRecordService;
import com.run.module.plan.service.IPlanStockService;
import com.run.module.sale.entity.SaleOutOrder;
import com.run.module.sale.entity.SaleOutOrderLine;
import com.run.module.sale.entity.SalePlatformTraffic;
import com.run.module.sale.mapper.SaleOutOrderMapper;
import com.run.module.sale.service.ISaleOutOrderLineService;
import com.run.module.sale.service.ISaleOutOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.sys.service.ISysBillNoService;
import com.run.utils.OPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 出库单 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-09
 */
@Service
@Primary
public class SaleOutOrderServiceImpl extends ServiceImpl<SaleOutOrderMapper, SaleOutOrder> implements ISaleOutOrderService {
    @Autowired
    private ISysBillNoService billNoService;
    @Autowired
    private ISaleOutOrderLineService outOrderLineService;
    @Autowired
    private IPlanStockService planStockService;
    @Autowired
    private IPlanStockRecordService planStockRecordService;

    /**
     * 出库单分布查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<SaleOutOrder> page(Map<String, Object> param) {
        LambdaQueryWrapper<SaleOutOrder> lambda = new QueryWrapper<SaleOutOrder>().lambda();
        //出库单
        lambda.like(!StrUtil.isEmptyIfStr(param.get("outOrderNo")), SaleOutOrder::getOutOrderNo, param.get("outOrderNo").toString().trim());
        //销售单
        lambda.like(!StrUtil.isEmptyIfStr(param.get("saleOrderNo")), SaleOutOrder::getOutOrderNo, param.get("saleOrderNo").toString().trim());
        //状态
        lambda.eq(!StrUtil.isEmptyIfStr(param.get("stat")), SaleOutOrder::getStat, param.get("stat"));
        lambda.orderByDesc(SaleOutOrder::getId);
        IPage<SaleOutOrder> page = this.page(new OPage<SaleOutOrder>().getPage(param), lambda);
        return page;
    }

    /**
     * 添加出库单
     *
     * @param outOrder
     * @return
     */
    @Override
    public SaleOutOrder create(SaleOutOrder outOrder) {
        createVerify(outOrder);
        //设置单号
        outOrder.setOutOrderNo(billNoService.getCode(SaleOutOrder.class));
        //保存主表数据
        this.save(outOrder);
        //保存明细
        List<SaleOutOrderLine> saleOutOrderLine = outOrder.getSaleOutOrderLineList();
        for (SaleOutOrderLine outOrderLine : saleOutOrderLine) {
            outOrderLine.setOutOrderId(outOrder.getId());
            outOrderLineService.save(outOrderLine);
        }
        return outOrder;
    }

    /**
     * 获取出库单
     *
     * @param id
     * @return
     */
    @Override
    public SaleOutOrder info(Long id) {
        SaleOutOrder outOrder = this.getById(id);
        outOrder.setSaleOutOrderLineList(outOrderLineService.lambdaSaleOutLine(id));
        return outOrder;
    }

    /**
     * 更新出库单
     *
     * @param outOrder
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleOutOrder update(SaleOutOrder outOrder) {
        updateVerify(outOrder);
        //修改主表
        this.updateById(outOrder);
        //修改明细
        outOrderLineService.updateSaleOutLine(outOrder);
        return null;
    }

    /**
     * 销售订单修改同时修改出库单
     *
     * @param outOrder
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleOutOrder saleUpdateOut(SaleOutOrder outOrder) {
        //通过销售订单ID查询出库单
        LambdaQueryWrapper<SaleOutOrder> lambda = new QueryWrapper<SaleOutOrder>().lambda();
        lambda.eq(SaleOutOrder::getSaleOrderId, outOrder.getSaleOrderId());
        List<SaleOutOrder> ourOrderList = this.list(lambda);
        if (CollectionUtils.isNotEmpty(ourOrderList)) {
            outOrder.setId(ourOrderList.get(0).getId());
            outOrder.setOutOrderNo(ourOrderList.get(0).getOutOrderNo());
            outOrder.setOutOrderDate(ourOrderList.get(0).getOutOrderDate());
            outOrder.setAwbNo(ourOrderList.get(0).getAwbNo());
            //调用修改方法
            this.update(outOrder);
        }
        return outOrder;
    }

    /**
     * 销售订单删除时同时删除出库单
     *
     * @param saleOrderId
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean saleDeleteOut(Long saleOrderId) {
        LambdaQueryWrapper<SaleOutOrder> lambda = new QueryWrapper<SaleOutOrder>().lambda();
        lambda.eq(SaleOutOrder::getSaleOrderId, saleOrderId);
        List<SaleOutOrder> outOrderList = this.list(lambda);
        if (CollectionUtils.isNotEmpty(outOrderList)) {
            for (SaleOutOrder saleOutOrder : outOrderList) {
                this.delete(saleOutOrder.getId());
            }
        }
        return false;
    }

    /**
     * 确认出库单
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean confirm(Long id) {
        SaleOutOrder outOrder = this.getById(id);
        outOrder.setSaleOutOrderLineList(outOrderLineService.lambdaSaleOutLine(id));
        //校验数据
        confirmVerify(outOrder);
        //设置日期
        outOrder.setOutOrderDate(new Date());
        //设置状态
        outOrder.setStat(StatEnum.FIVE.getCode());
        //更新数据
        this.updateById(outOrder);
        return true;
    }

    /**
     * 出库单删除
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        deleteVerify(id);
        //删除主表
        this.removeById(id);
        //删除明细
        outOrderLineService.deleteSaleOutLine(id);
        return true;
    }

    /***********************************************************私有方法************************************************/

    /**
     * 创建校验
     *
     * @param outOrder
     * @return
     */
    private boolean createVerify(SaleOutOrder outOrder) {
        return true;
    }

    /**
     * 创建校验
     *
     * @param outOrder
     * @return
     */
    private boolean updateVerify(SaleOutOrder outOrder) {
        return true;
    }

    /**
     * 删除校验
     *
     * @param id
     * @return
     */
    private boolean deleteVerify(Long id) {
        //判断是否存在
        SaleOutOrder outOrder = this.getById(id);
        if(outOrder == null){
            throw new RunException(String.format("出库单已不存在"));
        }
        //判断状态是否为制单状态
        if(StatEnum.ONE.getCode().equals(outOrder.getStat())){
            throw new RunException(String.format("出库单[%s],不为制单状态",outOrder.getOutOrderNo()));
        }
        return true;
    }

    /**
     * 确认验证
     *
     * @param outOrder
     * @return
     */
    private boolean confirmVerify(SaleOutOrder outOrder) {
        //判断状态是否为制单状态
        if (!StatEnum.ONE.getCode().equals(outOrder.getStat())) {
            throw new RunException(String.format("出库单[%s]不为制单状态，不可以确认", outOrder.getOutOrderNo()));
        }
        //判断明细库存是否足够
        List<SaleOutOrderLine> saleOutOrderLineList = outOrder.getSaleOutOrderLineList();
        if (CollectionUtils.isNotEmpty(saleOutOrderLineList)) {
            for (SaleOutOrderLine saleOutOrderLine : saleOutOrderLineList) {
                LambdaQueryWrapper<PlanStock> stockLambda = new QueryWrapper<PlanStock>().lambda();
                stockLambda.eq(PlanStock::getProductCode, saleOutOrderLine.getProductCode());
                List<PlanStock> stockList = planStockService.list(stockLambda);
                if (CollectionUtils.isEmpty(stockList)) {
                    throw new RunException(String.format("产品[%s]无库存", saleOutOrderLine.getProductCode()));
                } else {
                    PlanStock planStock = stockList.get(0);
                    BigDecimal stockNum = planStock.getStockNum();
                    //库存的可用数量不能小于订单数量
                    if (stockNum.compareTo(saleOutOrderLine.getSaleOrderNum()) < 0) {
                        throw new RunException(String.format("产品[%s]库存量[%s]小于订单量[%s]", saleOutOrderLine.getProductCode(), stockNum, saleOutOrderLine.getSaleOrderNum()));
                    }
                    PlanStockRecord planStockRecord = new PlanStockRecord();
                    planStockRecord.setPlanStockId(planStock.getId());
                    planStockRecord.setProductId(saleOutOrderLine.getProductId());
                    planStockRecord.setProductCode(saleOutOrderLine.getProductCode());
                    planStockRecord.setProductName(saleOutOrderLine.getProductName());
                    planStockRecord.setUnit(saleOutOrderLine.getUnit());
                    planStockRecord.setSpecs(saleOutOrderLine.getSpecs());
                    planStockRecord.setStockNum(saleOutOrderLine.getSaleOrderNum());
                    planStockRecord.setOrderId(outOrder.getId());
                    planStockRecord.setOrderNo(outOrder.getOutOrderNo());
                    planStockRecord.setOrderLineId(saleOutOrderLine.getId());
                    planStockRecordService.subtract(planStockRecord);

                    saleOutOrderLine.setPlanStockId(planStock.getId());
                    saleOutOrderLine.setCostPrice(planStock.getCostPrice());
                    saleOutOrderLine.setFinalCost(saleOutOrderLine.getSaleOrderNum().multiply(planStock.getCostPrice()));
                    //更新库存明细数据
                    outOrderLineService.updateById(saleOutOrderLine);
                }
            }
        }
        return true;
    }
}
