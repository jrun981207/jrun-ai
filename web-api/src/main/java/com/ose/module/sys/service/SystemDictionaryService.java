package com.ose.module.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ose.module.sys.model.SystemDictionary;
import com.ose.module.sys.model.vo.DictionaryVO;
import com.ose.module.sys.model.vo.SystemDictionaryVo;
import com.ose.utils.PageUtils;

import java.util.HashMap;
import java.util.List;


/**
 * <p>
 * 系统数据字典 服务类
 * </p>
 *
 * @author astupidcoder
 * @since 2022-02-13
 */
public interface SystemDictionaryService extends IService<SystemDictionary> {

    /**
     * 字典树查询
     * @return
     */
    List<SystemDictionaryVo> getDictionaryList();

    /**
     * 字典、字典项目添加
     * @param dictionaryVO
     * @return
     */
    SystemDictionary saveInfo(DictionaryVO dictionaryVO);

    /**
     * 字典、字典项修改
     * @param dictionaryVO
     * @return
     */
    SystemDictionary updateInfo(DictionaryVO dictionaryVO);

    /**
     * 字典、字典项删除
     * @param id
     * @return
     */
    boolean del(String id);

    /**
     * 字典项分布查询
     * @param param
     * @return
     */
    PageUtils getDictionaryItemList(HashMap<String,Object> param);
}
