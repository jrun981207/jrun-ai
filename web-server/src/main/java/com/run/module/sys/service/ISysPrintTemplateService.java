package com.run.module.sys.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.sys.entity.BO.RoleBo;
import com.run.module.sys.entity.SysPrintTemplate;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.module.sys.entity.SysRole;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 打印模板 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-08-20
 */
public interface ISysPrintTemplateService extends IService<SysPrintTemplate> {
    /**
     * 角色分页查询
     * @param param
     * @return
     */
    IPage<SysPrintTemplate> page(Map<String,Object> param);


    /**
     * 创建角色
     * @param printTemplate
     * @return
     */
    SysPrintTemplate create(SysPrintTemplate printTemplate);

    /**
     * 获取打印模板
     * @param id
     * @return
     */
    SysPrintTemplate info(Long id);

    /**
     * 更新角色
     * @param printTemplate
     * @return
     */
    SysPrintTemplate update(SysPrintTemplate printTemplate);

    /**
     * 删除数据
     * @param id
     * @return
     */
    boolean delete(Long id);
}
