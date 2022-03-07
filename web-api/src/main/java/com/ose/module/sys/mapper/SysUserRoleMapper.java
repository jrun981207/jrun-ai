package com.ose.module.sys.mapper;

import com.ose.module.sys.config.DataScopeConfig;
import com.ose.module.sys.entity.SysUserRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 系统用户角色 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-03-05
 */
@DataScope(type = DataScopeConfig.SYS_DICTIONARY)
@Mapper
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {

}
