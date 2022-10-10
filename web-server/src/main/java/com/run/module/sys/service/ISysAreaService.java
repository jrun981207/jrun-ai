package com.run.module.sys.service;

import com.run.module.sys.entity.SysArea;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.sys.entity.VO.SysAreaTreeVo;
import com.run.module.sys.entity.VO.SysMenuTreeVo;

import java.util.List;
import java.util.Map;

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
     * 查询所有数据
     * @return
     */
    List<SysAreaTreeVo> allTreeList(Map<String,Object> map);

    /**
     * 同步高德数据
     * @return
     */
    Boolean gordes();
}
