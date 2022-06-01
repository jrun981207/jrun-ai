package com.run.module.base.entity.Import;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class ProductImport {

    @ExcelProperty("产品编码")
    @NotBlank(message="产品编码不能为空")
    private String productCode;

    @ExcelProperty("产品名称")
    @NotBlank(message="产品名称不能为空")
    private String productName;

    @ExcelProperty("规格")
    @NotBlank(message="规格不能为空")
    private String specs;

    @ExcelProperty("单位")
    @NotBlank(message="单位不能为空")
    private String unit;
}
