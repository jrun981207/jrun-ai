package com.run.module.sale.mapper;

import com.run.module.sale.entity.SaleChatTraffic;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 微信流量 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-19
 */
@Mapper
@DataScope
public interface SaleChatTrafficMapper extends BaseMapper<SaleChatTraffic> {

}
