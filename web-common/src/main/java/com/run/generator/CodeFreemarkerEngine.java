package com.run.generator;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.builder.ConfigBuilder;
import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import com.baomidou.mybatisplus.generator.engine.AbstractTemplateEngine;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import javax.validation.constraints.NotNull;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CodeFreemarkerEngine extends FreemarkerTemplateEngine {

    @NotNull
    public AbstractTemplateEngine batchOutput() {
        try {
            ConfigBuilder config = this.getConfigBuilder();
            List<TableInfo> tableInfoList = config.getTableInfoList();
            tableInfoList.forEach((tableInfo) -> {
                Map<String, Object> objectMap = this.getObjectMap(config, tableInfo);
                Optional.ofNullable(config.getInjectionConfig()).ifPresent((t) -> {
                    t.beforeOutputFile(tableInfo, objectMap);
                    this.outputCustomFile(t.getCustomFile(), tableInfo, objectMap);
                });
                this.outputEntity(tableInfo, objectMap);
                this.outputMapper(tableInfo, objectMap);
                this.outputService(tableInfo, objectMap);
                this.outputController(tableInfo, objectMap);
                this.outputVo(tableInfo, objectMap);
                this.outputEnum(tableInfo, objectMap);
                this.outputVue(tableInfo, objectMap);
            });
            return this;
        } catch (Exception var3) {
            throw new RuntimeException("无法创建文件，请检查配置信息！", var3);
        }
    }

    /**
     * 输出VO类
     * @param tableInfo
     * @param objectMap
     */
    protected void outputVo(@NotNull TableInfo tableInfo, @NotNull Map<String, Object> objectMap) {

    }

    /**
     * 输出Vue文件
     * @param tableInfo
     * @param objectMap
     */
    protected void outputVue(@NotNull TableInfo tableInfo, @NotNull Map<String, Object> objectMap) {


    }

    /**
     * 输出Enum类
     * @param tableInfo
     * @param objectMap
     */
    protected void outputEnum(@NotNull TableInfo tableInfo, @NotNull Map<String, Object> objectMap) {

    }

}
