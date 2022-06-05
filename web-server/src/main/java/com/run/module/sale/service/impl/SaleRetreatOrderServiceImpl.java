package com.run.module.sale.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.exception.RunException;
import com.run.module.enums.common.StatEnum;
import com.run.module.sale.entity.BO.SaleOrderDiscernBo;
import com.run.module.sale.entity.SaleRetreatOrder;
import com.run.module.sale.entity.SaleRetreatOrderLine;
import com.run.module.sale.entity.SaleSaleOrder;
import com.run.module.sale.mapper.SaleRetreatOrderMapper;
import com.run.module.sale.service.ISaleRetreatOrderLineService;
import com.run.module.sale.service.ISaleRetreatOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.sale.service.ISaleSaleOrderLineService;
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
 * 退货订单 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-14
 */
@Service
@Primary
public class SaleRetreatOrderServiceImpl extends ServiceImpl<SaleRetreatOrderMapper, SaleRetreatOrder> implements ISaleRetreatOrderService {

    @Autowired
    private ISysBillNoService billNoService;
    @Autowired
    private ISaleRetreatOrderLineService retreatOrderLineService;
    @Autowired
    private ISaleSaleOrderLineService saleOrderLineService;


    /**
     * 退货订单分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<SaleRetreatOrder> page(Map<String, Object> param) {
        LambdaQueryWrapper<SaleRetreatOrder> lambda = new QueryWrapper<SaleRetreatOrder>().lambda();
        IPage<SaleRetreatOrder> page = this.page(new OPage<SaleRetreatOrder>().getPage(param), lambda);
        lambda.orderByDesc(SaleRetreatOrder::getId);
        return page;
    }

    /**
     * 添加退货订单
     *
     * @param retreatOrder
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleRetreatOrder create(SaleRetreatOrder retreatOrder) {
        //校验数据
        createVerify(retreatOrder);
        //设置订单号
        retreatOrder.setRetreatOrderNo(billNoService.getCode(SaleRetreatOrder.class));
        //保存数据
        this.save(retreatOrder);
        //保存明细
        retreatOrderLineService.createRetreatOrderLine(retreatOrder);
        return retreatOrder;
    }

    /**
     * 自动识别退货订单
     *
     * @param saleOrderDiscernBo
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleRetreatOrder discern(SaleOrderDiscernBo saleOrderDiscernBo) {
        return null;
    }

    /**
     * 获取退货订单
     *
     * @param id
     * @return
     */
    @Override
    public SaleRetreatOrder info(Long id) {
        //获取主表数据
        SaleRetreatOrder retreatOrder = this.getById(id);
        if (retreatOrder == null) {
            throw new RunException(String.format("当前订单已被删除"));
        }
        //获取明细数据
        retreatOrder.setRetreatOrderLineList(retreatOrderLineService.lambdaRetreatOrderLine(id));
        return retreatOrder;
    }

    /**
     * 更新退货订单
     *
     * @param retreatOrder
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleRetreatOrder update(SaleRetreatOrder retreatOrder) {
        //校验数据
        updateVerify(retreatOrder);
        //保存主表
        this.updateById(retreatOrder);
        //保存明细数据
        retreatOrderLineService.updateRetreatOrderLine(retreatOrder);
        return retreatOrder;
    }

    /**
     * 删除退货订单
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
        removeById(id);
        //删除明细
        retreatOrderLineService.deleteRetreatOrderLine(id);
        return true;
    }

    /**
     * 确认退货单
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean confirm(Long id) {
        //查询数据
        SaleRetreatOrder retreatOrder = this.getById(id);
        //校验数据
        confirmVerify(retreatOrder);
        //设置状态
        retreatOrder.setStat(StatEnum.FIVE.getCode());
        //更新主表数据
        this.updateById(retreatOrder);
        //回写数据
        List<SaleRetreatOrderLine> retreatOrderLineList = retreatOrderLineService.lambdaRetreatOrderLine(id);
        for (SaleRetreatOrderLine retreatOrderLine : retreatOrderLineList) {
            //修改对应销售单明细退货数量
            saleOrderLineService.updateSaleOrderLineRetreatNum(retreatOrderLine.getSaleOrderLineId(), retreatOrderLine.getRetreatNum());
        }
        return true;
    }

    /****************************************************************私有方法*****************************************************/

    /**
     * 添加数据校验
     *
     * @param retreatOrder
     */
    private void createVerify(SaleRetreatOrder retreatOrder) {
        //判断客户是否为空
        if (StrUtil.isEmptyIfStr(retreatOrder.getCustomerName())) {
            throw new RunException(String.format("客户不能为空"));
        }
        //判断明细数据是否为空
        List<SaleRetreatOrderLine> retreatOrderLineList = retreatOrder.getRetreatOrderLineList();
        if (CollectionUtils.isEmpty(retreatOrderLineList)) {
            throw new RunException(String.format("退货订单明细数据不能为空"));
        } else {
            for (SaleRetreatOrderLine retreatOrderLine : retreatOrderLineList) {
                //判断数量是否为空
                if (retreatOrderLine.getRetreatNum() == null) {
                    throw new RunException(String.format("数量不能为空"));
                }
            }
        }

    }

    /**
     * 添加数据校验
     *
     * @param retreatOrder
     */
    private void updateVerify(SaleRetreatOrder retreatOrder) {
        //查询原数据
        SaleRetreatOrder saleRetreatOrder = this.getById(retreatOrder.getId());
        //判断是否已被删除
        if (saleRetreatOrder == null) {
            throw new RunException(String.format("当前订单已被删除"));
        }
        //判断状态是否为制单状态
        if (!StatEnum.ONE.getCode().equals(saleRetreatOrder.getStat())) {
            throw new RunException(String.format("退货单[%s],不为制单状态不可修改", retreatOrder.getRetreatOrderNo()));
        }
        //判断客户是否为空
        if (StrUtil.isEmptyIfStr(retreatOrder.getCustomerName())) {
            throw new RunException(String.format("客户不能为空"));
        }
        //判断明细数据是否为空
        List<SaleRetreatOrderLine> retreatOrderLineList = retreatOrder.getRetreatOrderLineList();
        if (CollectionUtils.isEmpty(retreatOrderLineList)) {
            throw new RunException(String.format("退货订单明细数据不能为空"));
        } else {
            for (SaleRetreatOrderLine retreatOrderLine : retreatOrderLineList) {
                //判断数量是否为空
                if (retreatOrderLine.getRetreatNum() == null) {
                    throw new RunException(String.format("数量不能为空"));
                }
            }
        }

    }


    /**
     * 删除数据校验
     *
     * @param id
     */
    private void deleteVerify(Long id) {
        SaleRetreatOrder retreatOrder = this.getById(id);
        //判断是否已被删除
        if (retreatOrder == null) {
            throw new RunException(String.format("当前订单已被删除"));
        }
        //判断是否为制单状态
        if (!StatEnum.ONE.getCode().equals(retreatOrder.getStat())) {
            throw new RunException(String.format("退货单[%s]不为制单状态，不可删除", retreatOrder.getRetreatOrderNo()));
        }
    }

    /**
     * 确认数据校验
     *
     * @param retreatOrder
     */
    private void confirmVerify(SaleRetreatOrder retreatOrder) {
        //判断是否已被删除
        if (retreatOrder == null) {
            throw new RunException(String.format("当前订单已被删除"));
        }
        //判断是否为制单状态
        if (!StatEnum.ONE.getCode().equals(retreatOrder.getStat())) {
            throw new RunException(String.format("退货单[%s]不为制单状态，不可确认", retreatOrder.getRetreatOrderNo()));
        }
    }
}
