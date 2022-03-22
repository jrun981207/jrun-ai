package com.run.module.sys.mapper;

import com.run.module.sys.entity.SysUserRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 系统用户角色 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-03-22
 */
@Mapper
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {

    /**
     * 通过用户ID查询对应角色编码
     * @param userId
     * @return
     */
    List<String> getUserRoleCode(Long userId);
}
