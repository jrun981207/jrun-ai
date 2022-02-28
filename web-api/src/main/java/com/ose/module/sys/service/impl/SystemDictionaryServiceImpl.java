package com.ose.module.sys.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ose.config.CustomIdGenerator;
import com.ose.exception.OSEException;
import com.ose.module.sys.enums.SysDictionaryTypeEnum;
import com.ose.module.sys.mapper.SystemDictionaryMapper;
import com.ose.module.sys.entity.SystemDictionary;

import com.ose.module.sys.vo.DictionaryVO;
import com.ose.module.sys.vo.SystemDictionaryVo;
import com.ose.module.sys.service.SystemDictionaryService;
import com.ose.utils.OPage;
import com.ose.utils.PageUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.util.Base64Utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 系统数据字典 服务实现类
 * </p>
 *
 * @author astupidcoder
 * @since 2022-02-13
 */
@Service
@Primary
public class SystemDictionaryServiceImpl extends ServiceImpl<SystemDictionaryMapper, SystemDictionary> implements SystemDictionaryService {

    /**
     * 获取字典树列表
     *
     * @return
     */
    @Override
    public List<SystemDictionaryVo> getDictionaryList() {
        return getDictionaryLower(null);
    }

    /**
     * 添加字典、字典项
     *
     * @param dictionaryVO
     * @return
     */
    @Override
    public SystemDictionary saveInfo(DictionaryVO dictionaryVO) {
        //保存验证数据
        saveVerify(dictionaryVO);
        SystemDictionary dictionary = new SystemDictionary();
        //设置ID
        dictionary.setTissue(1L);
        dictionary.setValue(dictionaryVO.getValue());
        dictionary.setLabel(dictionaryVO.getLabel());
        dictionary.setType(dictionaryVO.getType());
        dictionary.setStat(dictionaryVO.getStat());
        dictionary.setSort(dictionaryVO.getSort());
        dictionary.setFatherId(dictionaryVO.getFatherId());
        this.save(dictionary);
        return dictionary;
    }

    /**
     * 更新字典、字典项
     *
     * @param dictionaryVO
     * @return
     */
    @Override
    public SystemDictionary updateInfo(DictionaryVO dictionaryVO) {
        //更新时验证数据
        updateVerify(dictionaryVO);
        SystemDictionary systemDictionary = this.getById(dictionaryVO.getId());
        systemDictionary.setValue(dictionaryVO.getValue());
        systemDictionary.setLabel(dictionaryVO.getLabel());
        systemDictionary.setType(dictionaryVO.getType());
        systemDictionary.setStat(dictionaryVO.getStat());
        systemDictionary.setSort(dictionaryVO.getSort());
        systemDictionary.setFatherId(dictionaryVO.getFatherId());
        this.updateById(systemDictionary);
        return systemDictionary;
    }

    /**
     * 删除字典、字典项
     *
     * @param id
     * @return
     */
    @Override
    public boolean del(String id) {
        //字典删除验证
        delVerify(id);
        //删除数据
        this.removeById(id);
        return true;
    }

    /**
     * 获取字典项分布查询
     *
     * @param param
     * @return
     */
    @Override
    public PageUtils getDictionaryItemList(HashMap<String, Object> param) {
        LambdaQueryWrapper<SystemDictionary> queryWrapper = new QueryWrapper<SystemDictionary>().lambda();
        queryWrapper.eq(SystemDictionary::getType, SysDictionaryTypeEnum.DICTIONARY_TYPE.getCode());
        queryWrapper.eq(SystemDictionary::getFatherId, param.get("id"));
        queryWrapper.like(!StrUtil.isEmptyIfStr(param.get("value")), SystemDictionary::getValue, param.get("value").toString().trim());
        IPage<SystemDictionary> page = this.page(new OPage<SystemDictionary>().getPage(param), queryWrapper);
        return new PageUtils(page);
    }

    /******************************************************************* 私有方法 *******************************************************************/

    /**
     * 通过ID获取对应下级字典
     *
     * @param id 上级ID
     * @return
     */
    private List<SystemDictionaryVo> getDictionaryLower(String id) {
        List<SystemDictionaryVo> dictionaryVoList = null;
        LambdaQueryWrapper<SystemDictionary> dwq = new QueryWrapper<SystemDictionary>().lambda();
        //ID是否为空 如果不为空，则查当前ID对应的下级字典数据；如果为空，则查最上级字典数据
        if (StringUtils.isNotBlank(id)) {
            dwq.eq(SystemDictionary::getFatherId, id);
        } else {
            dwq.isNull(SystemDictionary::getFatherId);
        }
        dwq.eq(SystemDictionary::getType, SysDictionaryTypeEnum.DICTIONARY.getCode());
        List<SystemDictionary> dictionaryList = this.list(dwq);
        if (CollectionUtils.isNotEmpty(dictionaryList)) {
            dictionaryVoList = new ArrayList<>();
            for (SystemDictionary systemDictionary : dictionaryList) {
                SystemDictionaryVo dictionaryVo = new SystemDictionaryVo();
                dictionaryVo.setId(systemDictionary.getId());//ID
                dictionaryVo.setKey(systemDictionary.getValue());//字典值
                dictionaryVo.setLabel(systemDictionary.getLabel());//字典名称
                dictionaryVo.setSort(systemDictionary.getSort());//字典排序
                dictionaryVo.setType(systemDictionary.getType());//字典类型
                dictionaryVo.setStat(systemDictionary.getStat());//字典状态
                dictionaryVo.setFatherId(systemDictionary.getFatherId());//字典父级ID
                dictionaryVo.setChildren(getDictionaryLower(systemDictionary.getId()));//下级字典
                dictionaryVoList.add(dictionaryVo);
            }
        }
        return dictionaryVoList;
    }

    /**
     * 字典保存验证
     *
     * @param dictionaryVO
     * @return
     */
    private boolean saveVerify(DictionaryVO dictionaryVO) {

        //字典值不能为空
        if (StrUtil.isBlank(dictionaryVO.getValue())) {
            throw new OSEException("字典值不能为空");
        }

        //字典名称不能为空
        if (StrUtil.isBlank(dictionaryVO.getLabel())) {
            throw new OSEException("字典名称不能为空");
        }

        //排序不能为空
        if (null == dictionaryVO.getSort()) {
            throw new OSEException("排序不能为空");
        }

        //类型不能为空
        if (null == dictionaryVO.getType()) {
            throw new OSEException("字典类型不能为空");
        }

        if (dictionaryVO.getType() == SysDictionaryTypeEnum.DICTIONARY.getCode()) {
            //字典类型：字典, 字典值不能重复
            LambdaQueryWrapper<SystemDictionary> queryWrapper = new QueryWrapper<SystemDictionary>().lambda();
            queryWrapper.eq(SystemDictionary::getValue, dictionaryVO.getValue());
            queryWrapper.eq(SystemDictionary::getType, SysDictionaryTypeEnum.DICTIONARY.getCode());
            List<SystemDictionary> dictionaryList = this.list(queryWrapper);
            if (CollectionUtils.isNotEmpty(dictionaryList)) {
                throw new OSEException(String.format("字典值[%s]已经存在,请重新输入字典值", dictionaryVO.getValue()));
            }
        } else if (dictionaryVO.getType() == SysDictionaryTypeEnum.DICTIONARY_TYPE.getCode()) {
            //字典类型：字典项，上级ID加字典值不能重复
            LambdaQueryWrapper<SystemDictionary> queryWrapper = new QueryWrapper<SystemDictionary>().lambda();
            queryWrapper.eq(SystemDictionary::getValue, dictionaryVO.getValue());
            queryWrapper.eq(SystemDictionary::getFatherId, dictionaryVO.getFatherId());
            queryWrapper.eq(SystemDictionary::getType, SysDictionaryTypeEnum.DICTIONARY_TYPE.getCode());
            List<SystemDictionary> dictionaryList = this.list(queryWrapper);
            if (CollectionUtils.isNotEmpty(dictionaryList)) {
                throw new OSEException(String.format("字典值[%s]已经存在,请重新输入字典值", dictionaryVO.getValue()));
            }
        }
        return true;
    }

    /**
     * 字典更新验证
     *
     * @param dictionaryVO
     * @return
     */
    private boolean updateVerify(DictionaryVO dictionaryVO) {
        SystemDictionary dictionary = this.getById(dictionaryVO.getId());
        //对象是否存在
        if (null == dictionary) {
            throw new OSEException(String.format("字典[%s]已不存在,请刷新", dictionaryVO.getLabel()));
        }

        //字典值不能为空
        if (StrUtil.isBlank(dictionaryVO.getValue())) {
            throw new OSEException("字典值不能为空");
        }

        //字典名称不能为空
        if (StrUtil.isBlank(dictionaryVO.getLabel())) {
            throw new OSEException("字典名称不能为空");
        }

        //排序不能为空
        if (null == dictionaryVO.getSort()) {
            throw new OSEException("排序不能为空");
        }

        //类型不能为空
        if (null == dictionaryVO.getType()) {
            throw new OSEException("字典类型不能为空");
        }

        if (dictionaryVO.getType() == SysDictionaryTypeEnum.DICTIONARY.getCode()) {
            //字典类型：字典, 字典值不能重复
            LambdaQueryWrapper<SystemDictionary> queryWrapper = new QueryWrapper<SystemDictionary>().lambda();
            queryWrapper.eq(SystemDictionary::getValue, dictionaryVO.getValue());
            queryWrapper.ne(SystemDictionary::getId, dictionaryVO.getId());
            List<SystemDictionary> dictionaryList = this.list(queryWrapper);
            if (CollectionUtils.isNotEmpty(dictionaryList)) {
                throw new OSEException(String.format("字典值[%s]已经存在,请重新输入字典值", dictionaryVO.getValue()));
            }
        } else if (dictionaryVO.getType() == SysDictionaryTypeEnum.DICTIONARY_TYPE.getCode()) {
            //字典类型：字典项，上级ID加字典值不能重复
            LambdaQueryWrapper<SystemDictionary> queryWrapper = new QueryWrapper<SystemDictionary>().lambda();
            queryWrapper.eq(SystemDictionary::getValue, dictionaryVO.getValue());
            queryWrapper.eq(SystemDictionary::getFatherId, dictionaryVO.getFatherId());
            queryWrapper.ne(SystemDictionary::getId, dictionaryVO.getId());
            List<SystemDictionary> dictionaryList = this.list(queryWrapper);
            if (CollectionUtils.isNotEmpty(dictionaryList)) {
                throw new OSEException(String.format("字典值[%s]已经存在,请重新输入字典值", dictionaryVO.getValue()));
            }
        }
        return true;
    }

    /**
     * 字典、字典项删除验证
     *
     * @param id
     * @return
     */
    private boolean delVerify(String id) {
        SystemDictionary dictionary = this.getById(id);
        if (null == dictionary) {
            throw new OSEException(String.format("当前字典已经不存在"));
        }
        if (dictionary.getType() == SysDictionaryTypeEnum.DICTIONARY.getCode()) {
            //如果为字典需判断，是否存在下级字典项
            LambdaQueryWrapper<SystemDictionary> queryWrapper = new QueryWrapper<SystemDictionary>().lambda();
            queryWrapper.eq(SystemDictionary::getFatherId, dictionary.getId());
            List<SystemDictionary> dictionaryList = this.list(queryWrapper);
            if (CollectionUtils.isNotEmpty(dictionaryList)) {
                throw new OSEException(String.format("字典[%s]存在下级字典不可删除", dictionary.getLabel()));
            }
        }
        return true;
    }
}
