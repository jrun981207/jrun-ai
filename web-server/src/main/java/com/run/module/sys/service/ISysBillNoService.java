package com.run.module.sys.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.base.entity.BasePlatformManage;
import com.run.module.sale.entity.SaleSaleOrder;
import com.run.module.sys.entity.SysBillNo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * <p>
 * 单号表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-08
 */
public interface ISysBillNoService extends IService<SysBillNo> {
    /**
     * 生成单号
     * @param cls
     * @return
     */
    String getCode(Class<?> cls);

    /**
     * 订单号分页查询
     * @param param
     * @return
     */
    IPage<SysBillNo> page(Map<String,Object> param);


    /**
     * 创建订单号
     * @param billNo
     * @return
     */
    SysBillNo create(SysBillNo billNo);

    /**
     * 更新订单号
     * @param billNo
     * @return
     */
    SysBillNo update(SysBillNo billNo);

    /**
     * 删除数据
     * @param id
     * @return
     */
    boolean delete(Long id);
    
}
