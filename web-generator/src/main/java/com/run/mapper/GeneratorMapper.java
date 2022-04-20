package com.run.mapper;

import Vo.GeneratorEnumVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.run.Vo.TableAttributeVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface GeneratorMapper  extends BaseMapper<GeneratorEnumVo> {

    List<HashMap<String,Object>> allTale();

    List<TableAttributeVo> tableAttribute(String table);
}
