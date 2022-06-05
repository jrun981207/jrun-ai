package com.run.module.sale.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.exception.RunException;
import com.run.module.sale.entity.SalePlatformTraffic;
import com.run.module.sale.entity.SaleRepairOrder;
import com.run.module.sale.mapper.SalePlatformTrafficMapper;
import com.run.module.sale.service.ISalePlatformTrafficService;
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
 * 平台流量 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-12
 */
@Service
@Primary
public class SalePlatformTrafficServiceImpl extends ServiceImpl<SalePlatformTrafficMapper, SalePlatformTraffic> implements ISalePlatformTrafficService {
    @Autowired
    private ISysBillNoService billNoService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<SalePlatformTraffic> page(Map<String, Object> param) {
        LambdaQueryWrapper<SalePlatformTraffic> lambda = new QueryWrapper<SalePlatformTraffic>().lambda();
        //平台流量号
        lambda.like(!StrUtil.isEmptyIfStr(param.get("platformTrafficNo")), SalePlatformTraffic::getPlatformTrafficNo, param.get("platformTrafficNo").toString().trim());
        //平台
        lambda.like(!StrUtil.isEmptyIfStr(param.get("platform")), SalePlatformTraffic::getPlatformName, param.get("platform").toString().trim());
        lambda.orderByDesc(SalePlatformTraffic::getId);
        IPage<SalePlatformTraffic> page = this.page(new OPage<SalePlatformTraffic>().getPage(param), lambda);
        return page;
    }

    /**
     * 添加平台流量
     *
     * @param repairOrder
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SalePlatformTraffic create(SalePlatformTraffic repairOrder) {
        //校验数据
        createVerify(repairOrder);
        //设置单号
        repairOrder.setPlatformTrafficNo(billNoService.getCode(SalePlatformTraffic.class));
        //保存数据
        this.save(repairOrder);
        return repairOrder;
    }

    /**
     * 更新平台流量
     *
     * @param repairOrder
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SalePlatformTraffic update(SalePlatformTraffic repairOrder) {
        //校验数据
        updateVerify(repairOrder);
        //更新数据
        this.updateById(repairOrder);
        return repairOrder;
    }

    /**
     * 删除平台流量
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
    private boolean createVerify(SalePlatformTraffic repairOrder) {
        //判断日期是否为空
        if (repairOrder.getPlatformTrafficDate() == null) {
            throw new RunException(String.format("日期不能为空"));
        }
        //判断平台是否为空
        if (StrUtil.isEmptyIfStr(repairOrder.getPlatformName())) {
            throw new RunException(String.format("平台不能为空，请选择"));
        }
        return true;
    }

    /**
     * 更新校验数据
     *
     * @param repairOrder
     * @return
     */
    private boolean updateVerify(SalePlatformTraffic repairOrder) {
        //判断日期是否为空
        if (repairOrder.getPlatformTrafficDate() == null) {
            throw new RunException(String.format("日期不能为空"));
        }
        //判断平台是否为空
        if (StrUtil.isEmptyIfStr(repairOrder.getPlatformName())) {
            throw new RunException(String.format("平台不能为空，请选择"));
        }
        //判断单据是否已补其他人删除
        SalePlatformTraffic salePlatformTraffic = this.getById(repairOrder.getId());
        if (salePlatformTraffic == null) {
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
        SalePlatformTraffic platformTraffic = this.getById(id);
        if (platformTraffic == null) {
            throw new RunException(String.format("当前单据已被其他人删除"));
        }
        return true;
    }
}
