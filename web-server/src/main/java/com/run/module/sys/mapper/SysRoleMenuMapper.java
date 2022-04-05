package com.run.module.sys.mapper;


import com.run.module.sys.entity.SysRoleMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.run.module.sys.entity.VO.AuthVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 系统角色菜单表 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-03-21
 */
@Mapper
public interface SysRoleMenuMapper extends BaseMapper<SysRoleMenu> {
    /**
     * 通过用户ID查询所对应的菜单权限
     * @param userId
     * @return
     */
    List<AuthVo> getUserRoleMenuAuth(Long userId);
}
