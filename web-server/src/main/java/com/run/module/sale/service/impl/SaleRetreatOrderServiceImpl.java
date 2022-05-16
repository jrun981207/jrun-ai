package com.run.module.sale.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.run.exception.RunException;
import com.run.module.sale.entity.BO.SaleOrderDiscernBo;
import com.run.module.sale.entity.SaleRetreatOrder;
import com.run.module.sale.mapper.SaleRetreatOrderMapper;
import com.run.module.sale.service.ISaleRetreatOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        //保存数据
        this.save(retreatOrder);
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
        return null;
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
        return null;
    }

    /**
     * 删除退休订单
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        return false;
    }

    /****************************************************************私有方法*****************************************************/

    /**
     * 添加数据校验
     *
     * @param retreatOrder
     */
    private void createVerify(SaleRetreatOrder retreatOrder) {

    }

    /**
     * 更新数据校验
     *
     * @param retreatOrder
     */
    private void updateVerify(SaleRetreatOrder retreatOrder) {

    }

    /**
     * 删除数据校验
     *
     * @param id
     */
    private void deleteVerify(Long id) {

    }
}
