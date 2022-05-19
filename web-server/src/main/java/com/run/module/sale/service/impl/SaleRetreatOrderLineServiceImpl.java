package com.run.module.sale.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.module.sale.entity.SaleRetreatOrder;
import com.run.module.sale.entity.SaleRetreatOrderLine;
import com.run.module.sale.mapper.SaleRetreatOrderLineMapper;
import com.run.module.sale.service.ISaleRetreatOrderLineService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 退货订单明细 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-14
 */
@Service
@Primary
public class SaleRetreatOrderLineServiceImpl extends ServiceImpl<SaleRetreatOrderLineMapper, SaleRetreatOrderLine> implements ISaleRetreatOrderLineService {

    /**
     * 保存退货明细数据
     *
     * @param retreatOrder
     * @return
     */
    @Override
    public SaleRetreatOrder createRetreatOrderLine(SaleRetreatOrder retreatOrder) {
        //获取明细数据
        List<SaleRetreatOrderLine> retreatOrderLineList = retreatOrder.getRetreatOrderLineList();
        //循环明细
        for (SaleRetreatOrderLine retreatOrderLine : retreatOrderLineList) {
            //设置主表ID
            retreatOrderLine.setRetreatId(retreatOrder.getId());
            //保存数据
            this.save(retreatOrderLine);
        }
        return retreatOrder;
    }

    /**
     * 通过主表ID获取明细数据
     *
     * @param id
     * @return
     */
    @Override
    public List<SaleRetreatOrderLine> lambdaRetreatOrderLine(Long id) {
        return this.list(new QueryWrapper<SaleRetreatOrderLine>().lambda().eq(SaleRetreatOrderLine::getRetreatId, id));
    }

    /**
     * 更新退货明细数据
     *
     * @param retreatOrder
     * @return
     */
    @Override
    public SaleRetreatOrder updateRetreatOrderLine(SaleRetreatOrder retreatOrder) {
        //删除原数据
        this.remove(new QueryWrapper<SaleRetreatOrderLine>().lambda().eq(SaleRetreatOrderLine::getRetreatId, retreatOrder.getId()));
        //获取明细数据
        List<SaleRetreatOrderLine> retreatOrderLineList = retreatOrder.getRetreatOrderLineList();
        if (CollectionUtils.isNotEmpty(retreatOrderLineList)) {
            //循环明细数据
            for (SaleRetreatOrderLine retreatOrderLine : retreatOrderLineList) {
                //设置主表ID
                retreatOrderLine.setRetreatId(retreatOrder.getId());
                //保存明细数据
                this.save(retreatOrderLine);
            }
        }
        return retreatOrder;
    }

    /**
     * 删除退货明细数据
     *
     * @param id
     * @return
     */
    @Override
    public boolean deleteRetreatOrderLine(Long id) {
        //删除数据
        this.remove(new QueryWrapper<SaleRetreatOrderLine>().lambda().eq(SaleRetreatOrderLine::getRetreatId, id));
        return true;
    }
}
