package com.run.module.sys.mapper;

import com.run.module.sys.entity.SysBillNo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 单号表 Mapper 接口
 * </p>
 *
 * @author Jrun
 * @since 2022-05-08
 */
@Mapper
public interface SysBillNoMapper extends BaseMapper<SysBillNo> {
    /**
     * 单号表数据行锁
     */
    void billNoRowLock(String tableName);
}
