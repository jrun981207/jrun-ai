package com.run.module.sys.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.exception.RunException;
import com.run.module.enums.common.WhetherEnum;
import com.run.module.enums.sys.MenuTypeEnum;
import com.run.module.sys.entity.SysArea;
import com.run.module.sys.entity.SysMenu;
import com.run.module.sys.entity.VO.GordesDistrictVo;
import com.run.module.sys.entity.VO.GordesStatusVo;
import com.run.module.sys.entity.VO.SysAreaTreeVo;
import com.run.module.sys.entity.VO.SysMenuTreeVo;
import com.run.module.sys.mapper.SysAreaMapper;
import com.run.module.sys.service.ISysAreaService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.poi.util.StringUtil;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 行政区域 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-10-09
 */
@Service
@Primary
public class SysAreaServiceImpl extends ServiceImpl<SysAreaMapper, SysArea> implements ISysAreaService {

    /**
     * 查询所有数据
     * @param map
     * @return
     */
    @Override
    public List<SysAreaTreeVo> allTreeList(Map<String, Object> map) {
        return getAreaTreeList(StrUtil.isEmptyIfStr(map.get("id"))?0:Long.parseLong(map.get("id").toString()));
    }

    /**
     * 同步高德数据
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public Boolean gordes() {
        String url = "https://restapi.amap.com/v3/config/district?subdistrict=10&key=19dce87c239ca2c772f09b371b097f79";
        //请求高德地图
        String gordes = HttpUtil.get(url);
        //数据转换
        GordesStatusVo gordesStatusVo = JSON.parseObject(gordes, GordesStatusVo.class);
        //判断是否获取成功 0：失败 1：成功
        if(gordesStatusVo.getStatus().equals(WhetherEnum.YES.getCode())){
            //保存数据
            saveGordesData(gordesStatusVo.getDistricts(), 0L);
        }
        return true;
    }

    /**
     * 保存同步高德数据
     * @param districts
     */
    private Boolean saveGordesData(String districts,Long parentId){
        List<GordesDistrictVo> gordesDistrictList = JSON.parseArray(districts, GordesDistrictVo.class);
        if(CollectionUtils.isNotEmpty(gordesDistrictList)){
            gordesDistrictList.forEach(district -> {
                Boolean isSave = true;
                SysArea area = new SysArea();
                //通过区域编码+名称查询数据是否已存在
                List<SysArea> areaList = this.list(new QueryWrapper<SysArea>().lambda().eq(SysArea::getAdCode, district.getAdcode()).eq(SysArea::getName, district.getName()));
                if(CollectionUtils.isNotEmpty(areaList)){
                    area = areaList.get(0);
                    isSave = false;
                }
                area.setParentId(parentId);//父级ID
                area.setCityCode(district.getCitycode());
                area.setAdCode(district.getAdcode());
                area.setName(district.getName());
                area.setCenter(district.getCenter());
                area.setLevel(district.getLevel());
                if(isSave){
                    this.save(area);
                }else{
                    this.updateById(area);
                }
                this.saveGordesData(district.getDistricts(),area.getId());
            });
        }
       return true;
    }


    private List<SysAreaTreeVo> getAreaTreeList(Long id) {
        List<SysAreaTreeVo> sysAreaVoList = new  ArrayList<SysAreaTreeVo>();
        LambdaQueryWrapper<SysArea> queryWrapper = new QueryWrapper<SysArea>().lambda();
        if (StrUtil.isEmptyIfStr(id)) {
            queryWrapper.eq(SysArea::getParentId, 0L);
        } else {
            queryWrapper.eq(SysArea::getParentId, id);
        }
        queryWrapper.orderByAsc(SysArea::getId);
        List<SysArea> sysMenuList = this.list(queryWrapper);
        if (CollectionUtils.isNotEmpty(sysMenuList)) {
            sysAreaVoList = new ArrayList<>();
            for (SysArea sysArea : sysMenuList) {
                SysAreaTreeVo sysAreaVo = new SysAreaTreeVo();
                //复制数据
                BeanUtil.copyProperties(sysArea, sysAreaVo);
                sysAreaVo.setKey(sysArea.getId());
                sysAreaVo.setLabel(sysArea.getName());
                sysAreaVo.setIsLeaf(CollectionUtils.isEmpty(this.list(new QueryWrapper<SysArea>().lambda().eq(SysArea::getParentId,sysArea.getId()))));
                //查询下级菜单
                //sysAreaVo.setChildren(getAreaTreeList(sysArea.getId()));
                sysAreaVoList.add(sysAreaVo);
            }
        }
        return sysAreaVoList;
    }
}
