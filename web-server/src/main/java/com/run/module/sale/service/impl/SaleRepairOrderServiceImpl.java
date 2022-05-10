package com.run.module.sale.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.exception.RunException;
import com.run.module.sale.entity.SaleRepairOrder;
import com.run.module.sale.mapper.SaleRepairOrderMapper;
import com.run.module.sale.service.ISaleRepairOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * <p>
 * 补单 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-10
 */
@Service
@Primary
public class SaleRepairOrderServiceImpl extends ServiceImpl<SaleRepairOrderMapper, SaleRepairOrder> implements ISaleRepairOrderService {
    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<SaleRepairOrder> page(Map<String, Object> param) {
        LambdaQueryWrapper<SaleRepairOrder> lambda = new QueryWrapper<SaleRepairOrder>().lambda();
        IPage<SaleRepairOrder> page = this.page(new OPage<SaleRepairOrder>().getPage(param), lambda);
        return page;
    }

    /**
     * 添加补单
     *
     * @param repairOrder
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleRepairOrder create(SaleRepairOrder repairOrder) {
        //保存数据
        this.save(repairOrder);
        return repairOrder;
    }

    /**
     * 更新补单
     *
     * @param repairOrder
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleRepairOrder update(SaleRepairOrder repairOrder) {
        return null;
    }

    /**
     * 删除补单
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        return false;
    }
}
