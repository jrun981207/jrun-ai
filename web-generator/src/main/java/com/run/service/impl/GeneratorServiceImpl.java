package com.run.service.impl;

import Vo.GeneratorEnumVo;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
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
}
