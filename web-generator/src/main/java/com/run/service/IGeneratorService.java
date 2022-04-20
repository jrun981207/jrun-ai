package com.run.service;


import Vo.GeneratorEnumVo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.run.Vo.TableAttributeVo;

import java.util.HashMap;
import java.util.List;

public interface IGeneratorService extends IService<GeneratorEnumVo> {
    /**
     * 获取数据库所有表
     * @return
     */
    List<HashMap<String,Object>> getAllTale();

    /**
     * 获取数据库所有表
     * @return
     */
    List<TableAttributeVo> getTableAttribute(String table);
}
