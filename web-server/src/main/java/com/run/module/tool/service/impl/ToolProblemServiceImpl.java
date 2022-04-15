package com.run.module.tool.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.exception.RunException;
import com.run.module.tool.entity.ToolProblem;
import com.run.module.tool.mapper.ToolProblemMapper;
import com.run.module.tool.service.IToolProblemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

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

    @Autowired
    private RocketMQTemplate rocketMQTemplate;

    /**
     * 分页查询问题列表
     * @param parma
     * @return
     */
    @Override
    public IPage getPage(Map<String, Object> parma) {
        rocketMQTemplate.convertAndSend("first-topic","问题中心查询");
        rocketMQTemplate.convertAndSend("first-topic","问题中心查询1");
        IPage<ToolProblem> page = this.page(new OPage<ToolProblem>().getPage(parma), getLambdaQuery(parma));
        return page;
    }

    /**
     * 新增问题
     * @param problem
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public ToolProblem create(ToolProblem problem) {
        this.save(problem);
        return problem;
    }

    /**
     * 更新问题
     * @param problem
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public ToolProblem modify(ToolProblem problem) {
        this.updateById(problem);
        return problem;
    }

    /**
     * 删除问题
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        this.removeById(id);
        return true;
    }

    /****************************************************************** 私有方法 *****************************************************************/
    private LambdaQueryWrapper<ToolProblem> getLambdaQuery(Map<String,Object> param){
        LambdaQueryWrapper<ToolProblem> lambda = new QueryWrapper<ToolProblem>().lambda();
        //菜单名称
        lambda.like(!StrUtil.isEmptyIfStr(param.get("menuName")),ToolProblem::getMenuName,param.get("menuName"));
        //问题描述
        lambda.like(!StrUtil.isEmptyIfStr(param.get("story")),ToolProblem::getStory,param.get("story"));
        //处理人
        lambda.like(!StrUtil.isEmptyIfStr(param.get("handler")),ToolProblem::getHandler,param.get("handler"));
        //问题状态
        lambda.eq(!StrUtil.isEmptyIfStr(param.get("problemType")),ToolProblem::getProblemType,param.get("problemType"));
        return lambda;
    }
}
