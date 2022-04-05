package com.run.module.tool.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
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
    @SaCheckLogin
    @GetMapping("page")
    public R getPage(@RequestParam Map<String, Object> map) {
        return R.ok(problemService.getPage(map));
    }

    /**
     * 新增问题
     * @param problem
     * @return
     */
    @SaCheckLogin
    @PostMapping("create")
    public R create(@RequestBody ToolProblem problem){
        return R.ok(problemService.create(problem));
    }

    /**
     * 更新问题
     * @param problem
     * @return
     */
    @SaCheckLogin
    @PostMapping("update")
    public R update(@RequestBody ToolProblem problem){
        return R.ok(problemService.modify(problem));
    }

    /**
     * 删除问题
     * @param id
     * @return
     */
    @SaCheckLogin
    @GetMapping("delete/{id}")
    public R delete(@PathVariable("id") Long id) {
        return R.ok(problemService.delete(id));
    }

}
