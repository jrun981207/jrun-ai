package com.ose.module.sys.mapper;

import com.ose.module.config.DataScopeConfig;
import com.ose.module.sys.entity.SysMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ose.module.sys.vo.SysMenuVo;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 系统菜单表 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-02-23
 */
@Mapper
@DataScope(type = DataScopeConfig.SYS_MENU)
public interface SysMenuMapper extends BaseMapper<SysMenu> {

}
