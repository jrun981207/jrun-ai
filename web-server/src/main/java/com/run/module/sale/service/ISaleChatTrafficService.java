package com.run.module.sale.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.sale.entity.SaleChatTraffic;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.sale.entity.SaleChatTraffic;

import java.util.Map;

/**
 * <p>
 * 微信流量 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-19
 */
public interface ISaleChatTrafficService extends IService<SaleChatTraffic> {
    /**
     * 微信流量分页查询
     *
     * @param param
     * @return
     */
    IPage<SaleChatTraffic> page(Map<String, Object> param);


    /**
     * 创建微信流量
     *
     * @param chatTraffic
     * @return
     */
    SaleChatTraffic create(SaleChatTraffic chatTraffic);

    /**
     * 更新微信流量
     *
     * @param chatTraffic
     * @return
     */
    SaleChatTraffic update(SaleChatTraffic chatTraffic);

    /**
     * 删除数据
     *
     * @param id
     * @return
     */
    boolean delete(Long id);
}
