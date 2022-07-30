package com.run.module.sys.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.run.module.sys.entity.SysDataPower;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.run.module.sys.entity.VO.SysDataPowerTreeVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 数据权限表 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-06-09
 */
@Mapper
public interface SysDataPowerMapper extends BaseMapper<SysDataPower> {

    List<HashMap<String,Object>> sysTableAll();

    List<HashMap<String,Object>> sysTableColumn(Page<HashMap<String, Object>> page, @Param("params") Map<String, Object> params);

}
