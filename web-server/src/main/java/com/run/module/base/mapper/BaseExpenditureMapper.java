package com.run.module.base.mapper;

import com.run.module.base.entity.BaseExpenditure;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 支出 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-20
 */
@Mapper
@DataScope
public interface BaseExpenditureMapper extends BaseMapper<BaseExpenditure> {

}
