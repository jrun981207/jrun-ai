package com.run.module.base.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.run.exception.RunException;
import com.run.module.base.entity.BasePlatformManage;
import com.run.module.base.entity.VO.PlatformManageTreeVo;
import com.run.module.base.mapper.BasePlatformManageMapper;
import com.run.module.base.service.IBasePlatformManageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import freemarker.template.SimpleDate;
import lombok.SneakyThrows;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.*;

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
        //父级ID
        if (param.get("parentId") != null) {
            lambda.eq(BasePlatformManage::getParentId, param.get("parentId"));
        }
        //平台
        lambda.like(!StrUtil.isEmptyIfStr(param.get("platform")), BasePlatformManage::getPlatformNumber, param.get("platform").toString().trim());
        //类型
        lambda.eq(!StrUtil.isEmptyIfStr(param.get("platformType")), BasePlatformManage::getPlatformType, param.get("platformType"));
        //排序
        lambda.orderByDesc( BasePlatformManage::getId);
        IPage<BasePlatformManage> page = this.page(new OPage<BasePlatformManage>().getPage(param), lambda);
        //判断是否为弹窗为弹窗查询需要处理以下内容
        if(!StrUtil.isEmptyIfStr(param.get("popup"))){
            List<BasePlatformManage> platformManageList = page.getRecords();
            if(CollectionUtils.isNotEmpty(platformManageList)){
                for (BasePlatformManage basePlatformManage : platformManageList) {
                    basePlatformManage.setIsLeaf(true);
                }
            }
        }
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
        //保存数据
        this.save(platformManage);
        //更新上级数据
        updateIsLeaf(platformManage.getParentId());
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
        //获取原数据
        BasePlatformManage platform = this.getById(platformManage.getId());
        //更新校验
        updateVerify(platformManage);
        //更新数据
        this.updateById(platformManage);
        //更新原上级数据
        updateIsLeaf(platform.getParentId());
        //更新现上级数据
        updateIsLeaf(platformManage.getParentId());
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
        BasePlatformManage platformManage = this.getById(id);
        //删除数据
        this.removeById(id);
        //更新上级数据
        updateIsLeaf(platformManage.getParentId());
        return true;
    }

    /**
     * 平台管理报表
     * @param param
     * @return
     */
    @SneakyThrows
    @Override
    public IPage<HashMap<String, Object>> platformExport(Map<String, Object> param) {
        if(!StrUtil.isEmptyIfStr(param.get("trafficDate"))){
            Date trafficDate = new Date();
            trafficDate.setTime(Long.parseLong(param.get("trafficDate").toString()));
            SimpleDateFormat sm = new SimpleDateFormat("yyyy-MM-dd");
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(trafficDate);
            //设置最小一天
            calendar.set(Calendar.DAY_OF_MONTH,calendar.getActualMinimum(Calendar.DATE));
            param.put("trafficStartDate",sm.format(calendar.getTime()));
            //设置取大一天
            calendar.set(Calendar.DAY_OF_MONTH,calendar.getActualMaximum(Calendar.DATE));
            param.put("trafficEndDate",sm.format(calendar.getTime()));
        }
        Page<HashMap<String, Object>> page = new OPage<HashMap<String, Object>>().getPage(param);
        page.setRecords(this.getBaseMapper().platformExport(page,param));
        return page;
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

    /**
     * 更新校验
     *
     * @param platformManage
     * @return
     */
    private boolean updateVerify(BasePlatformManage platformManage) {
        //获取原数据
        BasePlatformManage platform = this.getById(platformManage.getId());
        if (platform == null) {
            throw new RunException(String.format("当前订单已被删除"));
        }
        return true;
    }

    /**
     * 更新父级是否存在下级数据
     *
     * @param id
     * @return
     */
    private boolean updateIsLeaf(Long id) {
        //通过传进的ID进行查询数据，无数据不处理
        BasePlatformManage platformManage = this.getById(id);
        if (platformManage != null) {
            //查询对应下级数据
            LambdaQueryWrapper<BasePlatformManage> lambda = new QueryWrapper<BasePlatformManage>().lambda();
            lambda.eq(BasePlatformManage::getParentId, id);
            List<BasePlatformManage> platformManageList = this.list(lambda);
            if (CollectionUtils.isNotEmpty(platformManageList)) {
                platformManage.setIsLeaf(false);
            } else {
                platformManage.setIsLeaf(true);
            }
            this.updateById(platformManage);
        }
        return true;
    }
}
