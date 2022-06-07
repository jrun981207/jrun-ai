package com.run.module.sale.mapper;

import com.run.module.sale.entity.SaleRepairOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 补单 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-10
 */
@Mapper
@DataScope
public interface SaleRepairOrderMapper extends BaseMapper<SaleRepairOrder> {

}
