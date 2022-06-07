package com.run.module.sale.mapper;

import com.run.module.sale.entity.SaleSaleOrderLine;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 销售订单明细 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-06
 */
@Mapper
@DataScope
public interface SaleSaleOrderLineMapper extends BaseMapper<SaleSaleOrderLine> {

}
