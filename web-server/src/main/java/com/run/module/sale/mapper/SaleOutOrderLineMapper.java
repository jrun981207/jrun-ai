package com.run.module.sale.mapper;

import com.run.module.sale.entity.SaleOutOrderLine;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 出库单明细 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-09
 */
@Mapper
@DataScope
public interface SaleOutOrderLineMapper extends BaseMapper<SaleOutOrderLine> {

}
