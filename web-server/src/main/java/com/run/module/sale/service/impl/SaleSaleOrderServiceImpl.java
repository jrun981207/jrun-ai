package com.run.module.sale.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.run.exception.RunException;
import com.run.module.plan.entity.PlanInDepot;
import com.run.module.sale.entity.BO.SaleOrderDiscernBo;
import com.run.module.sale.entity.SaleSaleOrder;
import com.run.module.sale.entity.SaleSaleOrderLine;
import com.run.module.sale.mapper.SaleSaleOrderMapper;
import com.run.module.sale.service.ISaleSaleOrderLineService;
import com.run.module.sale.service.ISaleSaleOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.sys.entity.SysBillNo;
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
 * 销售订单 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-06
 */
@Service
@Primary
public class SaleSaleOrderServiceImpl extends ServiceImpl<SaleSaleOrderMapper, SaleSaleOrder> implements ISaleSaleOrderService {
    @Autowired
    private ISysBillNoService billNoService;
    @Autowired
    private ISaleSaleOrderLineService saleOrderLineService;

    /**
     * 销售订单分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<SaleSaleOrder> page(Map<String, Object> param) {
        LambdaQueryWrapper<SaleSaleOrder> lambda = new QueryWrapper<SaleSaleOrder>().lambda();
        IPage<SaleSaleOrder> page = this.page(new OPage<SaleSaleOrder>().getPage(param), lambda);
        //测试信息
        discern(new SaleOrderDiscernBo());
        return page;
    }

    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleSaleOrder create(SaleSaleOrder saleOrder) {
        //设置单号
        saleOrder.setSaleOrderNo(billNoService.getCode(SaleSaleOrder.class));
        this.save(saleOrder);
        List<SaleSaleOrderLine> saleOrderLineList = saleOrder.getSaleOrderLineList();
        for (SaleSaleOrderLine saleSaleOrderLine : saleOrderLineList) {
            saleSaleOrderLine.setSaleOrderId(saleOrder.getId());
            saleOrderLineService.save(saleSaleOrderLine);
        }
        return saleOrder;
    }

    /**
     * 识别销售订单
     * @param saleOrderDiscernBo
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleSaleOrder discern(SaleOrderDiscernBo saleOrderDiscernBo) {
        SaleSaleOrder saleSaleOrder = new SaleSaleOrder();
        String discern = "0508 复大平台 58.2 10\n" +
                "[修复液 1\n" +
                "反弹斑排色液 1]\n" +
                "舒琴 18802043849 广东省 广州市 番禺区 南村镇 番禺万博二路粤海公寓2818房";
        String[] split = discern.split("\n");
        System.out.println(split[0]);
        //获取明细信息
        String saleOrderLine = discern.substring(discern.indexOf("[")+1, discern.indexOf("]"));
        System.out.println(saleOrderLine);
        System.out.println(split[split.length-1]);
        return saleSaleOrder;
    }

    @Override
    public SaleSaleOrder info(Long id) {
        SaleSaleOrder saleOrder = this.getById(id);
        saleOrder.setSaleOrderLineList(saleOrderLineService.lambdaSaleOrderLine(id));
        return saleOrder;
    }

    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleSaleOrder update(SaleSaleOrder saleOrder) {
        this.updateById(saleOrder);
        saleOrderLineService.updateSaleOrderLine(saleOrder);
        return saleOrder;
    }

    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        this.removeById(id);
        saleOrderLineService.deleteSaleOrderLine(id);
        return true;
    }
}
