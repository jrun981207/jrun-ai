package com.run.module.sale.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.run.module.sale.entity.SaleOutOrder;
import com.run.module.sale.entity.SaleOutOrderLine;
import com.run.module.sale.entity.SaleSaleOrder;
import com.run.module.sale.entity.SaleSaleOrderLine;
import com.run.module.sale.mapper.SaleOutOrderLineMapper;
import com.run.module.sale.service.ISaleOutOrderLineService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 出库单明细 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-09
 */
@Service
@Primary
public class SaleOutOrderLineServiceImpl extends ServiceImpl<SaleOutOrderLineMapper, SaleOutOrderLine> implements ISaleOutOrderLineService {
    /**
     * 通过主表ID查询明细数据
     * @param saleOutId
     * @return
     */
    @Override
    public List<SaleOutOrderLine> lambdaSaleOutLine(Long saleOutId) {
        return this.list(new QueryWrapper<SaleOutOrderLine>().lambda().eq(SaleOutOrderLine::getOutOrderId,saleOutId));
    }

    /**
     * 更新明细
     * @param outOrder
     * @return
     */
    @Override
    public boolean updateSaleOutLine(SaleOutOrder outOrder) {
        //先删除明细数据
        this.remove(new QueryWrapper<SaleOutOrderLine>().lambda().eq(SaleOutOrderLine::getOutOrderId,outOrder.getId()));
        //设置主表ID
        List<SaleOutOrderLine> saleOutOrderLine = outOrder.getSaleOutOrderLineList();
        for (SaleOutOrderLine outOrderLine : saleOutOrderLine) {
            outOrderLine.setOutOrderId(outOrder.getId());
            this.save(outOrderLine);
        }
        return true;
    }

    /**
     * 删除明细
     * @param saleOutId
     * @return
     */
    @Override
    public boolean deleteSaleOutLine(Long saleOutId) {
        this.remove(new QueryWrapper<SaleOutOrderLine>().lambda().eq(SaleOutOrderLine::getOutOrderId,saleOutId));
        return true;
    }
}
