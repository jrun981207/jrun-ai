package com.run.module.sys.service;

import com.run.module.sys.entity.SysArea;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 行政区域 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-10-09
 */
public interface ISysAreaService extends IService<SysArea> {

    /**
     * 同步高德数据
     * @return
     */
    Boolean gordes();
}
