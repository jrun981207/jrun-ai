package com.ose.module.sys.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ose.module.sys.config.DataScopeConfig;
import com.ose.module.sys.entity.SysUser;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 用户表  Mapper 接口
 * </p>
 *
 * @author astupidcoder
 * @since 2021-10-04
 */
@DataScope(type = DataScopeConfig.SYS_DICTIONARY)
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

}
