package com.run.generator;


import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.TemplateType;
import com.baomidou.mybatisplus.generator.config.po.TableField;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.fill.Column;
import com.run.bean.BeanEntity;
import com.run.config.AppConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;

/**
 * 代码自动生成器
 *
 * @author 青苗
 * @since 2021-10-31
 */
@Component
public class QmCodeGenerator {
    @Autowired
    private AppConfig appConfig;

    /**
     * 执行生成
     *
     */
    public void execute() {
        Map<String, Object> stringObjectMap = new HashMap<>();
        // 代码生成
        FastAutoGenerator.create(appConfig.generatorUrl, appConfig.generatorName, appConfig.generatorPassword)
                // 全局配置
                .globalConfig((scanner, builder) -> builder.author("小蒋")
                        .outputDir("D://Start//generator")//指定输出地址
                        .dateType(DateType.ONLY_DATE)
                        .enableSwagger()
                        .fileOverride())
                // 包配置
                .packageConfig(builder -> builder.parent("com.run.module")//设置父包名
                        .moduleName("sys")//设置父包模块名
                        .pathInfo(Collections.singletonMap(OutputFile.mapperXml,"D://Start//generator"))
                        .build()
                )
                //注入配置
                .injectionConfig(builder ->builder.beforeOutputFile((tableInfo, objectMap) -> {
                    List<TableField> commonFields = tableInfo.getCommonFields();
                    commonFields.forEach(tableField ->{
                        TableField.MetaInfo metaInfo = tableField.getMetaInfo();
                        System.err.println("我是备注"+metaInfo.getRemarks());
                    });
                })
                )
                // 模板配置
                .templateConfig(builder -> builder.disable(TemplateType.XML))
                // 策略配置
                .strategyConfig((scanner, builder) -> builder.addInclude(getTables("sys_user"))
                        .controllerBuilder().enableRestStyle().enableHyphenStyle()
                        .entityBuilder().enableLombok().disableSerialVersionUID().addTableFills(
                                new Column("create_id", FieldFill.INSERT),
                                new Column("create_by", FieldFill.INSERT),
                                new Column("create_date", FieldFill.INSERT),
                                new Column("update_by", FieldFill.UPDATE),
                                new Column("update_date", FieldFill.UPDATE)
                        ).addSuperEntityColumns("id", "create_id", "create_by", "create_date",
                                "update_by", "update_date", "deleted")
                        .logicDeleteColumnName("deleted")
                        .superClass(BeanEntity.class)
                        .build())
                // 模板渲染引擎
                .templateEngine(new CodeTemplateEngine())
                // 执行
                .execute();
    }


    protected static List<String> getTables(String tables) {
        return "all".equals(tables) ? Collections.emptyList() : Arrays.asList(tables.split(","));
    }
}
