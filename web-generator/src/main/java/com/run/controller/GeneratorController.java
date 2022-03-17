package com.run.controller;


import com.run.utils.R;
import com.run.genaraator.CodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/generator/")
public class GeneratorController {
    @Autowired
    private CodeGenerator codeGenerator;
    @GetMapping("create")
    public R create(){
        codeGenerator.execute();
        return R.ok();
    }
}
