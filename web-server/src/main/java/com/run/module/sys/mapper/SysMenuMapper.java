package com.run.module.sys.mapper;

import com.run.module.sys.entity.SysMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 系统菜单表 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-03-13
 */
@DataScope
@Mapper
public interface SysMenuMapper extends BaseMapper<SysMenu> {

}
