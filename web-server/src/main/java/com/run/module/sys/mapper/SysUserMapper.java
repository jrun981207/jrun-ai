package com.run.module.sys.mapper;

import com.run.module.sys.entity.SysUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 用户表  Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-03-10
 */
@DataScope
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

}
