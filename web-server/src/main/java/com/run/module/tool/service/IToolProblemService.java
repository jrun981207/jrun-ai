package com.run.module.tool.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.tool.entity.ToolProblem;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * <p>
 * 问题列表 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-22
 */
public interface IToolProblemService extends IService<ToolProblem> {

    /**
     * 分页查询问题列表
     * @param parma
     * @return
     */
    IPage getPage(Map<String,Object> parma);

    /**
     * 新增问题
     * @param problem
     * @return
     */
    ToolProblem create(ToolProblem problem);

    /**
     * 更新问题
     * @param problem
     * @return
     */
    ToolProblem modify(ToolProblem problem);

    /**
     * 删除问题
     * @param id
     * @return
     */
    boolean delete(Long id);
}
