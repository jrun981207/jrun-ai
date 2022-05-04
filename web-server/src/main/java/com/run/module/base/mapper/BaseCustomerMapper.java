package com.run.module.base.mapper;

import com.run.module.base.entity.BaseCustomer;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 客户 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Mapper
public interface BaseCustomerMapper extends BaseMapper<BaseCustomer> {

}
