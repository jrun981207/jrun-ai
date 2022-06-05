package com.run.module.sale.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.exception.RunException;
import com.run.module.sale.entity.SaleRepairOrder;
import com.run.module.sale.entity.SaleRetreatOrder;
import com.run.module.sale.mapper.SaleRepairOrderMapper;
import com.run.module.sale.service.ISaleRepairOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.sys.service.ISysBillNoService;
import com.run.utils.OPage;
import org.springframework.beans.factory.annotation.Autowired;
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
    @Autowired
    private ISysBillNoService billNoService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<SaleRepairOrder> page(Map<String, Object> param) {
        LambdaQueryWrapper<SaleRepairOrder> lambda = new QueryWrapper<SaleRepairOrder>().lambda();
        //补单号
        lambda.like(!StrUtil.isEmptyIfStr(param.get("saleRepairNo")), SaleRepairOrder::getSaleRepairNo, param.get("saleRepairNo").toString().trim());
        //平台
        lambda.like(!StrUtil.isEmptyIfStr(param.get("platform")), SaleRepairOrder::getSaleRepairNo, param.get("platform").toString().trim());
        lambda.orderByDesc(SaleRepairOrder::getId);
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
        //校验数据
        createVerify(repairOrder);
        //设置单号
        repairOrder.setSaleRepairNo(billNoService.getCode(SaleRepairOrder.class));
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
        //校验数据
        updateVerify(repairOrder);
        //更新数据
        this.updateById(repairOrder);
        return repairOrder;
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
        //校验数据
        deleteVerify(id);
        //删除数据
        this.removeById(id);
        return true;
    }

    /********************************************************************私有方法****************************************************************/

    /**
     * 添加校验数据
     *
     * @param repairOrder
     * @return
     */
    private boolean createVerify(SaleRepairOrder repairOrder) {
        //判断日期是否为空
        if (repairOrder.getSaleRepairDate() == null) {
            throw new RunException(String.format("日期不能为空"));
        }
        //判断平台是否为空
        if (StrUtil.isEmptyIfStr(repairOrder.getPlatformName())) {
            throw new RunException(String.format("平台不能为空，请选择"));
        }
        //判断金额是否为空
        if (repairOrder.getSaleRepairAmount() == null) {
            throw new RunException(String.format("金额不能为空,请输入金额"));
        }
        return true;
    }

    /**
     * 更新校验数据
     *
     * @param repairOrder
     * @return
     */
    private boolean updateVerify(SaleRepairOrder repairOrder) {
        //判断日期是否为空
        if (repairOrder.getSaleRepairDate() == null) {
            throw new RunException(String.format("日期不能为空"));
        }
        //判断平台是否为空
        if (StrUtil.isEmptyIfStr(repairOrder.getPlatformName())) {
            throw new RunException(String.format("平台不能为空，请选择"));
        }
        //判断金额是否为空
        if (repairOrder.getSaleRepairAmount() == null) {
            throw new RunException(String.format("金额不能为空,请输入金额"));
        }
        //判断单据是否已补其他人删除
        SaleRepairOrder saleRepairOrder = this.getById(repairOrder.getId());
        if (saleRepairOrder == null) {
            throw new RunException(String.format("当前单据已被其他人删除"));
        }
        return true;
    }

    /**
     * 删除校验数据
     *
     * @param id
     * @return
     */
    private boolean deleteVerify(Long id) {
        //判断单据是否已补其他人删除
        SaleRepairOrder repairOrder = this.getById(id);
        if (repairOrder == null) {
            throw new RunException(String.format("当前单据已被其他人删除"));
        }
        return true;
    }
}
