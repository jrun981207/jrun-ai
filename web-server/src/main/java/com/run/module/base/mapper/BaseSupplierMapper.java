package com.run.module.base.mapper;

import com.run.module.base.entity.BaseSupplier;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 供应商 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-19
 */
@Mapper
@DataScope
public interface BaseSupplierMapper extends BaseMapper<BaseSupplier> {

}
