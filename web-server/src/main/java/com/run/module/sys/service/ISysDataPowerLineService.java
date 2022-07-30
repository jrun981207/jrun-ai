package com.run.module.sys.service;

import com.run.module.sys.entity.SysDataPower;
import com.run.module.sys.entity.SysDataPowerLine;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 数据权限明细表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-06-09
 */
public interface ISysDataPowerLineService extends IService<SysDataPowerLine> {
    /**
     * 更新明细数据
     * @param dataPower
     * @return
     */
    List<SysDataPowerLine> updateDataPowerList(SysDataPower dataPower);

    /**
     * 通过主表ID查询明细数据
     * @param id
     * @return
     */
    List<SysDataPowerLine> lambdaSaleOrderLine(Long id);
}
