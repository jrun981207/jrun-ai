package com.run.module.base.mapper;

import com.run.module.base.entity.BaseProduct;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 产品 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Mapper
public interface BaseProductMapper extends BaseMapper<BaseProduct> {

}
