package com.run.module.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.base.entity.BaseCustomer;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.base.entity.BaseProduct;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * 客户 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
public interface IBaseCustomerService extends IService<BaseCustomer> {
    /**
     * 客户管理分页查询
     * @param param
     * @return
     */
    IPage<BaseCustomer> page(Map<String,Object> param);


    /**
     * 创建客户管理
     * @param customer
     * @return
     */
    BaseCustomer create(BaseCustomer customer);

    /**
     * 更新客户管理
     * @param customer
     * @return
     */
    BaseCustomer update(BaseCustomer customer);

    /**
     * 删除数据
     * @param id
     * @return
     */
    boolean delete(Long id);

    /**
     * 客户报表分页查询
     * @param param
     * @return
     */
    IPage<HashMap<String,Object>> pageCustomerReport(Map<String,Object> param);

    /**
     * 客户订单分页查询
     * @param param
     * @return
     */
    IPage<HashMap<String,Object>> pageCustomerOrderReport(Map<String,Object> param);

    /**
     * 客户订单明细查询
     * @param param
     * @return
     */
    IPage<HashMap<String,Object>> pageCustomerOrderListReport(Map<String,Object> param);
}
