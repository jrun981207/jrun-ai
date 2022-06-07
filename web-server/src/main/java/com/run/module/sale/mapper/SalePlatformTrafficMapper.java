package com.run.module.sale.mapper;

import com.run.module.sale.entity.SalePlatformTraffic;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 平台流量 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-12
 */
@Mapper
@DataScope
public interface SalePlatformTrafficMapper extends BaseMapper<SalePlatformTraffic> {

}
