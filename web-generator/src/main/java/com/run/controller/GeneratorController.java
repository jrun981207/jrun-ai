package com.run.controller;


import com.run.Bo.GeneratorBo;
import com.run.service.IGeneratorService;
import com.run.utils.R;
import com.run.genaraator.CodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/generator/")
public class GeneratorController {
    @Autowired
    private CodeGenerator codeGenerator;
    @Autowired
    private IGeneratorService generatorService;

    /**
     * 获取所有表
     * @return
     */
    @GetMapping("all-table")
    public R getAllTale(){
        return R.ok(generatorService.getAllTale());
    }

    @PostMapping("create")
    public R create(@RequestBody GeneratorBo generatorBo){
        codeGenerator.execute(generatorBo);
        return R.ok();
    }

    /**
     * 获取表字段属性
     * @return
     */
    @GetMapping("table-attribute/{table}")
    public R getTableAttribute(@PathVariable("table") String table){
        return R.ok(generatorService.getTableAttribute(table));
    }

}
