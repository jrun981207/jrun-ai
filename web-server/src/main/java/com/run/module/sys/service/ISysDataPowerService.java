package com.run.module.sys.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.sys.entity.SysDataPower;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.sys.entity.SysDataPowerLine;
import com.run.module.sys.entity.VO.SysDataPowerTreeVo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 数据权限表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-06-09
 */
public interface ISysDataPowerService extends IService<SysDataPower> {

    /**
     * 列表查询
     *
     * @param map
     * @return
     */
    IPage<SysDataPower> page(HashMap<String, Object> map);

    /**
     * 查询所有数据（给select下拉）
     * @return
     */
    List<SysDataPowerTreeVo> allTreeList();
    /**
     * 添加数据权限
     *
     * @param dataPower
     * @return
     */
    SysDataPower create(SysDataPower dataPower);

    /**
     * 查询数据权限
     * @param id
     * @return
     */
    SysDataPower info(Long id );

    /**
     * 更新数据权限
     * @param sysDataPower
     * @return
     */
    SysDataPower update(SysDataPower sysDataPower);


    /**
     * 删除数据权限
     * @param id
     * @return
     */
    boolean delete(Long id );

    /**
     * 获取数据库所有表
     *
     * @return
     */
    List<HashMap<String, Object>> sysTableAll();

    /**
     * 获取数据库所有表
     *
     * @return
     */
    IPage<HashMap<String, Object>> sysTableColumn(Map<String, Object> param);
}
