package com.run.module.sale.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.sale.entity.SaleSaleOrder;
import com.run.module.sale.entity.SaleSaleOrderLine;
import com.run.module.sale.mapper.SaleSaleOrderLineMapper;
import com.run.module.sale.service.ISaleSaleOrderLineService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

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

    /**
     * 销售明细分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<SaleSaleOrderLine> listPage(Map<String, Object> param) {
        LambdaQueryWrapper<SaleSaleOrderLine> lambda = new QueryWrapper<SaleSaleOrderLine>().lambda();
        if (!StrUtil.isEmptyIfStr(param.get("saleOrderId"))) {
            lambda.eq(SaleSaleOrderLine::getSaleOrderId, param.get("saleOrderId"));
        }
        IPage<SaleSaleOrderLine> page = this.page(new OPage<SaleSaleOrderLine>().getPage(param), lambda);
        return page;
    }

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

    /**
     * 更新退货数量
     *
     * @param id
     * @param retreatNum
     * @return
     */
    @Override
    public boolean updateSaleOrderLineRetreatNum(Long id, BigDecimal retreatNum) {
        //查询销售订单明细数据
        SaleSaleOrderLine saleOrderLine = this.getById(id);
        //更新退货数量
        saleOrderLine.setRetreatNum((saleOrderLine.getRetreatNum() == null ? BigDecimal.ZERO : saleOrderLine.getRetreatNum()).add(retreatNum));
        //更新销售订单明细
        this.updateById(saleOrderLine);
        return true;
    }
}
