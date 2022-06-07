package com.run.module.base.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.annotations.DataSource;
import com.baomidou.mybatisplus.annotations.SqlParser;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.base.entity.BasePlatformManage;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import mybatis.mate.annotation.DataScope;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 平台管理 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-02
 */
@Mapper
@DataScope
public interface BasePlatformManageMapper extends BaseMapper<BasePlatformManage> {

    /**
     * 平台管理报表
     *
     * @param page
     * @param param
     * @return
     * */
    List<HashMap<String, Object>> platformExport(IPage<HashMap<String, Object>> page, @Param("params") Map<String, Object> param);
}
