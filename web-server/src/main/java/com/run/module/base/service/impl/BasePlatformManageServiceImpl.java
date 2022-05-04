package com.run.module.base.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.exception.RunException;
import com.run.module.base.entity.BasePlatformManage;
import com.run.module.base.mapper.BasePlatformManageMapper;
import com.run.module.base.service.IBasePlatformManageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.sys.entity.BO.RoleBo;
import com.run.module.sys.entity.SysRole;
import com.run.utils.OPage;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 平台管理 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-02
 */
@Service
@Primary
public class BasePlatformManageServiceImpl extends ServiceImpl<BasePlatformManageMapper, BasePlatformManage> implements IBasePlatformManageService {

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<BasePlatformManage> page(Map<String, Object> param) {
        LambdaQueryWrapper<BasePlatformManage> lambda = new QueryWrapper<BasePlatformManage>().lambda();
        //平台
        lambda.like(!StrUtil.isEmptyIfStr(param.get("platform")),BasePlatformManage :: getPlatform,param.get("platform").toString().trim());
        //类型
        lambda.eq(!StrUtil.isEmptyIfStr(param.get("platformType")),BasePlatformManage :: getPlatformType,param.get("platformType"));
        IPage<BasePlatformManage> page = this.page(new OPage<BasePlatformManage>().getPage(param), lambda);
        return page;
    }

    /**
     * 创建
     *
     * @param platformManage
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public BasePlatformManage create(BasePlatformManage platformManage) {
        //验证数据
        createVerify(platformManage);
        this.save(platformManage);
        return platformManage;
    }

    /**
     * 更新
     *
     * @param platformManage
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public BasePlatformManage update(BasePlatformManage platformManage) {
        //更新数据
        this.updateById(platformManage);
        return platformManage;
    }

    /**
     * 删除
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        //删除数据
        this.removeById(id);
        return true;
    }

    /*********************************************************** 私有方法 ************************************************/

    /**
     * 创建校验
     *
     * @param platformManage
     * @return
     */
    private boolean createVerify(BasePlatformManage platformManage) {

        return true;
    }
}
