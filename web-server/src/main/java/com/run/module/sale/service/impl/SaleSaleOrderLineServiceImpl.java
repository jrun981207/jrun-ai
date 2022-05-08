package com.run.module.sale.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.run.module.sale.entity.SaleSaleOrder;
import com.run.module.sale.entity.SaleSaleOrderLine;
import com.run.module.sale.mapper.SaleSaleOrderLineMapper;
import com.run.module.sale.service.ISaleSaleOrderLineService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 销售订单明细 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-06
 */
@Service
@Primary
public class SaleSaleOrderLineServiceImpl extends ServiceImpl<SaleSaleOrderLineMapper, SaleSaleOrderLine> implements ISaleSaleOrderLineService {

    @Override
    public List<SaleSaleOrderLine> lambdaSaleOrderLine(Long saleOrderId) {
        LambdaQueryWrapper<SaleSaleOrderLine> lambda = new QueryWrapper<SaleSaleOrderLine>().lambda();
        lambda.eq(SaleSaleOrderLine::getSaleOrderId, saleOrderId);
        return this.list(lambda);
    }

    /**
     * 修改明细数据
     *
     * @param saleOrder
     * @return
     */
    @Override
    public boolean updateSaleOrderLine(SaleSaleOrder saleOrder) {
        this.remove(new QueryWrapper<SaleSaleOrderLine>().lambda().eq(SaleSaleOrderLine::getSaleOrderId, saleOrder.getId()));
        List<SaleSaleOrderLine> saleOrderLineList = saleOrder.getSaleOrderLineList();
        for (SaleSaleOrderLine saleSaleOrderLine : saleOrderLineList) {
            saleSaleOrderLine.setCreateId(null);
            saleSaleOrderLine.setCreateBy(null);
            saleSaleOrderLine.setCreateDate(null);
            saleSaleOrderLine.setUpdateId(null);
            saleSaleOrderLine.setUpdateBy(null);
            saleSaleOrderLine.setUpdateDate(null);
            this.save(saleSaleOrderLine);
        }
        return false;
    }

    @Override
    public boolean deleteSaleOrderLine(Long saleOrderId) {
        this.remove(new QueryWrapper<SaleSaleOrderLine>().lambda().eq(SaleSaleOrderLine::getSaleOrderId, saleOrderId));
        return true;
    }
}
