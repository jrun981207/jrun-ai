package com.run.module.sale.entity.VO;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.run.bean.BeanEntity;
import com.run.module.sale.entity.SaleOutOrderLine;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 出库单
 * </p>
 *
 * @author Jrun
 * @since 2022-05-09
 */
@Data
public class SaleOutOrderExport {

    @Excel(name = "出库单号")
    private String outOrderNo = null;
}
