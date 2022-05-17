package com.run.module.base.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.exception.RunException;
import com.run.module.base.entity.BasePlatformManage;
import com.run.module.base.entity.VO.PlatformManageTreeVo;
import com.run.module.base.mapper.BasePlatformManageMapper;
import com.run.module.base.service.IBasePlatformManageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.enums.sys.MenuTypeEnum;
import com.run.module.sys.entity.BO.RoleBo;
import com.run.module.sys.entity.SysMenu;
import com.run.module.sys.entity.SysRole;
import com.run.module.sys.entity.VO.SysMenuTreeVo;
import com.run.utils.OPage;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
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
        //第一级数据
        if (!StrUtil.isEmptyIfStr(param.get("parentId"))) {
            lambda.eq(BasePlatformManage::getParentId, param.get("parentId"));
        }
        //平台
        lambda.like(!StrUtil.isEmptyIfStr(param.get("platform")), BasePlatformManage::getPlatform, param.get("platform").toString().trim());
        //类型
        lambda.eq(!StrUtil.isEmptyIfStr(param.get("platformType")), BasePlatformManage::getPlatformType, param.get("platformType"));
        IPage<BasePlatformManage> page = this.page(new OPage<BasePlatformManage>().getPage(param), lambda);
        return page;
    }

    /**
     * 通过条件查询对应数据
     *
     * @param param
     * @return
     */
    @Override
    public List<BasePlatformManage> pagePlatformList(Map<String, Object> param) {
        LambdaQueryWrapper<BasePlatformManage> lambda = new QueryWrapper<BasePlatformManage>().lambda();
        //父级ID
        if (!StrUtil.isEmptyIfStr(param.get("parentId"))) {
            lambda.eq(BasePlatformManage::getParentId, param.get("parentId"));
        }
        return this.list(lambda);
    }

    /**
     * 获取所有数据树结构
     *
     * @param param
     * @return
     */
    @Override
    public List<PlatformManageTreeVo> allTreeList(Map<String, Object> param) {
        return getPlatformManageTreeList(null);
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
     * 循环查询树结构数据
     *
     * @param id
     * @return
     */
    private List<PlatformManageTreeVo> getPlatformManageTreeList(Long id) {
        List<PlatformManageTreeVo> platformManageTreeVoList = null;
        LambdaQueryWrapper<BasePlatformManage> queryWrapper = new QueryWrapper<BasePlatformManage>().lambda();
        if (StrUtil.isEmptyIfStr(id)) {
            queryWrapper.eq(BasePlatformManage::getParentId, 0L);
        } else {
            queryWrapper.eq(BasePlatformManage::getParentId, id);
        }
        queryWrapper.orderByAsc(BasePlatformManage::getId);
        List<BasePlatformManage> platformManageList = this.list(queryWrapper);
        if (CollectionUtils.isNotEmpty(platformManageList)) {
            platformManageTreeVoList = new ArrayList<>();
            for (BasePlatformManage platformManage : platformManageList) {
                PlatformManageTreeVo platformManageTreeVo = new PlatformManageTreeVo();
                //复制数据
                BeanUtil.copyProperties(platformManage, platformManageTreeVo);
                platformManageTreeVo.setKey(platformManage.getId());
                platformManageTreeVo.setLabel(platformManage.getPlatformName());
                //查询下级菜单
                platformManageTreeVo.setChildren(getPlatformManageTreeList(platformManage.getId()));
                platformManageTreeVoList.add(platformManageTreeVo);
            }
        }
        return platformManageTreeVoList;
    }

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
