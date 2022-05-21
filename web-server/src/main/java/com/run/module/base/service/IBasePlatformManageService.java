package com.run.module.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.base.entity.BasePlatformManage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.base.entity.VO.PlatformManageTreeVo;
import com.run.module.sys.entity.BO.RoleBo;
import com.run.module.sys.entity.SysRole;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 平台管理 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-02
 */
public interface IBasePlatformManageService extends IService<BasePlatformManage> {
    /**
     * 平台管理分页查询
     * @param param
     * @return
     */
    IPage<BasePlatformManage> page(Map<String,Object> param);

    /**
     * 平台管理通过条件查询
     * @param param
     * @return
     */
    List<BasePlatformManage> pagePlatformList(Map<String,Object> param);

    /**
     * 获取所有数据树结构
     * @param param
     * @return
     */
    List<PlatformManageTreeVo> allTreeList(Map<String,Object> param);


    /**
     * 创建平台管理
     * @param platformManage
     * @return
     */
    BasePlatformManage create(BasePlatformManage platformManage);

    /**
     * 更新平台管理
     * @param platformManage
     * @return
     */
    BasePlatformManage update(BasePlatformManage platformManage);

    /**
     * 删除数据
     * @param id
     * @return
     */
    boolean delete(Long id);

    /**
     * 平台管理报表
     * @param param
     * @return
     */
    IPage<HashMap<String,Object>> platformExport(Map<String,Object> param);
}
