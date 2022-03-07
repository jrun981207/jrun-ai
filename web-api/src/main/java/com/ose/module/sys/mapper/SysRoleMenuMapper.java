package com.ose.module.sys.mapper;

import com.ose.module.sys.config.DataScopeConfig;
import com.ose.module.sys.entity.SysRoleMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 系统角色菜单表 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-03-02
 */
@DataScope(type = DataScopeConfig.SYS_DICTIONARY)
@Mapper
public interface SysRoleMenuMapper extends BaseMapper<SysRoleMenu> {

}
