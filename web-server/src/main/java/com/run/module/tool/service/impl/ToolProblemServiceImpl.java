package com.run.module.tool.service.impl;

import com.run.module.tool.entity.ToolProblem;
import com.run.module.tool.mapper.ToolProblemMapper;
import com.run.module.tool.service.IToolProblemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 问题列表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-22
 */
@Service
@Primary
public class ToolProblemServiceImpl extends ServiceImpl<ToolProblemMapper, ToolProblem> implements IToolProblemService {

}
