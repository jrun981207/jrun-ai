package com.run.module.plan.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.exception.RunException;
import com.run.module.plan.entity.PlanInDepot;
import com.run.module.plan.entity.PlanStock;
import com.run.module.plan.mapper.PlanStockMapper;
import com.run.module.plan.service.IPlanStockService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * <p>
 * 库存 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-05
 */
@Service
@Primary
public class PlanStockServiceImpl extends ServiceImpl<PlanStockMapper, PlanStock> implements IPlanStockService {

    /**
     * 库存分布查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<PlanStock> page(Map<String, Object> param) {
        LambdaQueryWrapper<PlanStock> lambda = new QueryWrapper<PlanStock>().lambda();
        //产品编码
        if (StrUtil.isEmptyIfStr(param.get("productCode"))) {
            lambda.and(wrapper -> wrapper.like(PlanStock::getProductCode, param.get("productCode").toString().trim()).or().like(PlanStock::getProductName, param.get("productCode").toString().trim()));
        }
        lambda.orderByDesc(PlanStock::getId);
        IPage<PlanStock> page = this.page(new OPage<PlanStock>().getPage(param), lambda);
        return page;
    }

    /**
     * 库存更新
     *
     * @param stock
     * @return 只更新成本价
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public PlanStock update(PlanStock stock) {
        PlanStock planStock = this.getById(stock.getId());
        planStock.setCostPrice(stock.getCostPrice());
        this.updateById(planStock);
        return planStock;
    }
}
