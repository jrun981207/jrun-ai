package com.run.module.sys.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.exception.RunException;
import com.run.module.sys.entity.SysPrintTemplate;
import com.run.module.sys.mapper.SysPrintTemplateMapper;
import com.run.module.sys.service.ISysPrintTemplateService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * <p>
 * 打印模板 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-08-20
 */
@Service
@Primary
public class SysPrintTemplateServiceImpl extends ServiceImpl<SysPrintTemplateMapper, SysPrintTemplate> implements ISysPrintTemplateService {

    /**
     * 打印模板分页查询
     * @param param
     * @return
     */
    @Override
    public IPage<SysPrintTemplate> page(Map<String, Object> param) {
        LambdaQueryWrapper<SysPrintTemplate> lambda = new QueryWrapper<SysPrintTemplate>().lambda();
        IPage<SysPrintTemplate> page = this.page(new OPage<SysPrintTemplate>().getPage(param), lambda);
        return page;
    }


    /**
     * 创建打印模板
     * @param printTemplate
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysPrintTemplate create(SysPrintTemplate printTemplate) {
        //验证数据
        createVerify(printTemplate);
        //保存数据
        this.save(printTemplate);
        //返回数据
        return printTemplate;
    }

    /**
     * 通过ID获取打印模板
     * @param id
     * @return
     */
    @Override
    public SysPrintTemplate info(Long id) {
        return this.getById(id);
    }

    /**
     * 更新打印模板
     * @param printTemplate
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysPrintTemplate update(SysPrintTemplate printTemplate) {
        //验证数据
        updateVerify(printTemplate);
        //更新数据
        this.updateById(printTemplate);
        return printTemplate;
    }

    /**
     * 删除打印模板
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        //验证数据
        deleteVerify(id);
        this.removeById(id);
        return true;
    }

    /********************************************************私有方法*********************************************/

    /**
     * 创建数据校验
     *
     * @param printTemplate
     * @return
     */
    private boolean createVerify(SysPrintTemplate printTemplate) {
        //判断菜单名称不能为空
       if(StrUtil.isEmptyIfStr(printTemplate.getMenuName())){
           throw new RunException(String.format("菜单名称不能为空"));
       }
       //判断模板名称不能为空
        if(StrUtil.isEmptyIfStr(printTemplate.getTemplateName())){
            throw new RunException(String.format("模样名称不能为空"));
        }
        return true;
    }

    /**
     * 修改数据校验
     *
     * @param printTemplate
     * @return
     */
    private boolean updateVerify(SysPrintTemplate printTemplate) {
        SysPrintTemplate sysPrintTemplate = this.getById(printTemplate.getId());
        if(sysPrintTemplate == null){
            throw new RunException(String.format("当前有模板已被删除,请刷新页面 ID[%s]",printTemplate.getId()));
        }
        return true;
    }

    /**
     * 删除校验
     *
     * @param id
     * @return
     */
    private boolean deleteVerify(Long id) {
        SysPrintTemplate printTemplate = this.getById(id);
        //判断是否为空
        if(printTemplate == null ){
            throw new RunException(String.format("当前模板已被删除"));
        }
        return true;
    }
}
