package com.run.generator;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.po.TableField;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import com.run.bean.BeanEntity;
import com.run.config.AppConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class CodeGenerator {
    @Autowired
    private AppConfig appConfig;

    /**
     * 代码生成方法
     */
    public void execute() {
        FastAutoGenerator
                //数据库配置
                .create(appConfig.generatorUrl, appConfig.generatorName, appConfig.generatorPassword)
                //全局配置
                .globalConfig(builder -> {
                    builder.author("作者") // 作者
                            .fileOverride() // 覆盖已生成文件
                            .outputDir("D://Start//generator") //指定输出目录
                            .dateType(DateType.ONLY_DATE); //时间策略
                })

                //包配置
                .packageConfig(builder -> {
                    builder.parent("com.run.module")//设置父包名
                            .moduleName("sys")//设置模块名
                            .pathInfo(Collections.singletonMap(OutputFile.mapperXml, "D://Start//generator"));
                })
                //注入配置
                .injectionConfig(builder ->builder.beforeOutputFile((tableInfo, objectMap) -> {
                            List<TableField> commonFields = tableInfo.getCommonFields();
                            commonFields.forEach(tableField ->{
                                TableField.MetaInfo metaInfo = tableField.getMetaInfo();

                            });
                        })
                )
                //策略配置
                .strategyConfig(builder -> {
                    builder.addInclude("sys_user") //设置需要生成的表名
                            .addTablePrefix("t_") //设置过滤表前缀
                            //Entity 策略配置
                            .entityBuilder()
                            .enableLombok() // 开启 lombok 模型
                            .disableSerialVersionUID() //禁用生成 serialVersionUID
                            .superClass(BeanEntity.class) // 设置父类
                            .addSuperEntityColumns("id", "create_id", "create_by", "create_date", "update_id", "update_by", "update_date", "deleted") //添加父类公共字段
                            .logicDeleteColumnName("deleted") // 逻辑删除字段名
                            //Controller策略配置
                            .controllerBuilder()
                            .enableRestStyle() //开启生成@RestController 控制器
                            .enableHyphenStyle() // 开启驼峰转连字符
                            //Mapper策略配置
                            .mapperBuilder()
                            .enableMapperAnnotation(); //开启 @Mapper 注解
                })
                .templateEngine(new CodeFreemarkerEngine()) // 使用Freemarker引擎模板，默认的是Velocity引擎模板
                .execute();
    }
}
