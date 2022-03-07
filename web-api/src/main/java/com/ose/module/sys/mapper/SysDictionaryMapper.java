package com.ose.module.sys.mapper;

import com.ose.module.sys.config.DataScopeConfig;
import com.ose.module.sys.entity.SysDictionary;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 系统数据字典 Mapper 接口
 * </p>
 *
 * @author astupidcoder
 * @since 2022-02-13
 */
@DataScope(type = DataScopeConfig.SYS_DICTIONARY)
@Mapper
public interface SysDictionaryMapper extends BaseMapper<SysDictionary> {

}
