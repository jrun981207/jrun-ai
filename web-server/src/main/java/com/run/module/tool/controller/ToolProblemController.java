package com.run.module.tool.controller;

import com.run.module.enums.tool.ToolProblemTyeEnum;
import com.run.module.tool.entity.ToolProblem;
import com.run.module.tool.service.IToolProblemService;
import com.run.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 问题列表 前端控制器
 * </p>
 *
 * @author Jrun
 * @since 2022-03-22
 */
@RestController
@RequestMapping("/tool/problem/")
public class ToolProblemController {
    @Autowired
    private IToolProblemService problemService;

    /**
     * 分页查询问题列表
     *
     * @param map
     * @return
     */
    @GetMapping("page")
    public R getPage(@RequestParam Map<String, Object> map) {
        return R.ok(problemService.getPage(map));
    }

    /**
     * 新增问题
     * @param problem
     * @return
     */
    @PostMapping("create")
    public R create(@RequestBody ToolProblem problem){
        return R.ok(problemService.create(problem));
    }

    /**
     * 更新问题
     * @param problem
     * @return
     */
    @PostMapping("update")
    public R update(@RequestBody ToolProblem problem){
        return R.ok(problemService.modify(problem));
    }

}
