package com.run.service.impl;

import Vo.GeneratorEnumVo;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.Vo.TableAttributeVo;
import com.run.mapper.GeneratorMapper;
import com.run.service.IGeneratorService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;


@Service
@Primary
public class GeneratorServiceImpl extends ServiceImpl<GeneratorMapper, GeneratorEnumVo> implements IGeneratorService {

    @Override
    public List<HashMap<String, Object>> getAllTale() {
        return this.baseMapper.allTale();
    }

    /**
     * 获取表中所有字段属性
     * @param table
     * @return
     */
    @Override
    public List<TableAttributeVo> getTableAttribute(String table) {
        return this.baseMapper.tableAttribute(table);
    }
}
