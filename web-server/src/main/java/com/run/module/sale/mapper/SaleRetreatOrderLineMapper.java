package com.run.module.sale.mapper;

import com.run.module.sale.entity.SaleRetreatOrderLine;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 退货订单明细 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-14
 */
@Mapper
@DataScope
public interface SaleRetreatOrderLineMapper extends BaseMapper<SaleRetreatOrderLine> {

}
