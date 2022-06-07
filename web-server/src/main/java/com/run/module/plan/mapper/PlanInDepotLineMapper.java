package com.run.module.plan.mapper;

import com.run.module.plan.entity.PlanInDepotLine;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 入库明细 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Mapper
@DataScope
public interface PlanInDepotLineMapper extends BaseMapper<PlanInDepotLine> {

}
