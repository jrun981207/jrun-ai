package com.run.service;


import Vo.GeneratorEnumVo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.HashMap;
import java.util.List;

public interface IGeneratorService extends IService<GeneratorEnumVo> {
    /**
     * 获取数据库所有表
     * @return
     */
    List<HashMap<String,Object>> getAllTale();
}
