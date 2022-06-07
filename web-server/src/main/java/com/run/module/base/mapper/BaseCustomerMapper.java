package com.run.module.base.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.run.module.base.entity.BaseCustomer;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 客户 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Mapper
@DataScope
public interface BaseCustomerMapper extends BaseMapper<BaseCustomer> {

    /**
     * 客户报表SQL
     *
     * @param page
     * @param params
     * @return
     */
    List<HashMap<String, Object>> customerReport(Page<HashMap<String, Object>> page, @Param("params") Map<String, Object> params);

    /**
     * 客户订单报表SQL
     *
     * @param page
     * @param params
     * @return
     */
    List<HashMap<String, Object>> pageCustomerOrderReport(Page<HashMap<String, Object>> page, @Param("params") Map<String, Object> params);


    /**
     * 客户订单明细报表SQL
     *
     * @param page
     * @param params
     * @return
     */
    List<HashMap<String, Object>> pageCustomerOrderListReport(Page<HashMap<String, Object>> page, @Param("params") Map<String, Object> params);

}
