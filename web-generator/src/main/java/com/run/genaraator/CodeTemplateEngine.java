package com.run.genaraator;

import Vo.GeneratorEnumVo;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.generator.config.builder.ConfigBuilder;
import com.baomidou.mybatisplus.generator.config.po.TableField;
import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import com.baomidou.mybatisplus.generator.engine.AbstractTemplateEngine;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;

import javax.validation.constraints.NotNull;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CodeTemplateEngine extends VelocityTemplateEngine {
    @Override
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
     *
     * @param tableInfo
     * @param objectMap
     */
    protected void outputVo(@NotNull TableInfo tableInfo, @NotNull Map<String, Object> objectMap) {

    }

    /**
     * 输出Vue文件
     *
     * @param tableInfo
     * @param objectMap
     */
    protected void outputVue(@NotNull TableInfo tableInfo, @NotNull Map<String, Object> objectMap) {

    }

    /**
     * 输出Enum类
     *
     * @param tableInfo
     * @param objectMap
     */
    protected void outputEnum(@NotNull TableInfo tableInfo, @NotNull Map<String, Object> objectMap) {
        String outputDir = this.getConfigBuilder().getGlobalConfig().getOutputDir();//指定输出的目录
        String parent = this.getConfigBuilder().getPackageConfig().getParent();//指定的包名
        String entityFile = outputDir + File.separator + StrUtil.replace(parent, ".", File.separator) + File.separator + "Enum" + File.separator + "%s" + this.suffixJavaOrKt();
        //普通字段
        List<TableField> fields = tableInfo.getFields();
        fields.forEach(tableField -> {
            TableField.MetaInfo metaInfo = tableField.getMetaInfo();
            String remarks = metaInfo.getRemarks();
            String[] split = remarks.split(":");
            if (split.length > 1 && StrUtil.isNotEmpty(split[1])) {
                String[] strEnumList = split[1].split(";");
                if (strEnumList.length > 0) {
                    List<GeneratorEnumVo> generatorEnumList = new ArrayList<>();
                    for (String strEnum : strEnumList) {
                        String[] enumValue = strEnum.split("、");
                        if (enumValue.length == 3) {
                            GeneratorEnumVo generatorEnumVo = new GeneratorEnumVo();
                            generatorEnumVo.setKey(enumValue[0]);
                            generatorEnumVo.setValue(enumValue[1]);
                            generatorEnumVo.setName(enumValue[2]);
                            generatorEnumList.add(generatorEnumVo);
                        }
                    }
                    if (generatorEnumList.size() > 0) {
                        String propertyName = tableField.getPropertyName().substring(0, 1).toUpperCase() + tableField.getPropertyName().substring(1);
                        objectMap.put("enumName", propertyName);//参数名
                        objectMap.put("enumValueList", generatorEnumList);//枚举值
                        this.outputFile(new File(String.format(entityFile, propertyName + "Enum")), objectMap, "/templates/enum.java.vm");

                    }
                }
            }
        });
    }
}
