package com.run.module.sale.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.run.module.sale.entity.SaleSaleOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataColumn;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 销售订单 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-06
 */
@Mapper
@DataScope(type = "SALE_ORDER", value = {
        // 这里 DataScope 作用于整个类，优先级小于方法 DataScope 注解
        @DataColumn(name = "create_id")
})
public interface SaleSaleOrderMapper extends BaseMapper<SaleSaleOrder> {
    /**
     * 销售主从分页查询
     *
     * @param page
     * @param params
     * @return
     */
    List<HashMap<String, Object>> masterPage(Page<HashMap<String, Object>> page, @Param("params") Map<String, Object> params);
}
