package com.run.module.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.run.module.sys.entity.SysDataPower;
import com.run.module.sys.entity.SysDataPowerLine;
import com.run.module.sys.mapper.SysDataPowerLineMapper;
import com.run.module.sys.service.ISysDataPowerLineService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

/**
 * <p>
 * 数据权限明细表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-06-09
 */
@Service
@Primary
public class SysDataPowerLineServiceImpl extends ServiceImpl<SysDataPowerLineMapper, SysDataPowerLine> implements ISysDataPowerLineService {

    /**
     * 更新明细数据
     * @param dataPower
     * @return
     */
    @Override
    public List<SysDataPowerLine> updateDataPowerList(SysDataPower dataPower) {
        //删除原明细数据
        this.remove(new QueryWrapper<SysDataPowerLine>().lambda().eq(SysDataPowerLine::getDataPowerId,dataPower.getId()));
        //保存明细
        for (SysDataPowerLine dataPowerLine : dataPower.getDataPowerLineList()) {
            dataPowerLine.setDataPowerId(dataPower.getId());
            this.save(dataPowerLine);
        }
        return dataPower.getDataPowerLineList();
    }

    /**
     * 通过主表ID查询明细数据
     * @param id
     * @return
     */
    @Override
    public List<SysDataPowerLine> lambdaSaleOrderLine(Long id) {
        return this.list(new QueryWrapper<SysDataPowerLine>().lambda().eq(SysDataPowerLine::getDataPowerId,id));
    }
}
