package com.run.module.plan.mapper;

import com.run.module.plan.entity.PlanStockRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 库存记录 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-05
 */
@Mapper
@DataScope
public interface PlanStockRecordMapper extends BaseMapper<PlanStockRecord> {

}
