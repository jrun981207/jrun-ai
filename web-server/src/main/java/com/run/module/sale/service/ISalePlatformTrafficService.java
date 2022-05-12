package com.run.module.sale.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.sale.entity.SalePlatformTraffic;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.sale.entity.SaleRepairOrder;

import java.util.Map;

/**
 * <p>
 * 平台流量 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-12
 */
public interface ISalePlatformTrafficService extends IService<SalePlatformTraffic> {

    /**
     * 平台流量分页查询
     *
     * @param param
     * @return
     */
    IPage<SalePlatformTraffic> page(Map<String, Object> param);


    /**
     * 创建平台流量
     *
     * @param platformTraffic
     * @return
     */
    SalePlatformTraffic create(SalePlatformTraffic platformTraffic);

    /**
     * 更新平台流量
     *
     * @param platformTraffic
     * @return
     */
    SalePlatformTraffic update(SalePlatformTraffic platformTraffic);

    /**
     * 删除数据
     *
     * @param id
     * @return
     */
    boolean delete(Long id);

}
