package com.run.module.base.entity.VO;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

/**
 * <p>
 * 出库单
 * </p>
 *
 * @author Jrun
 * @since 2022-05-09
 */
@Data
public class PlatformReportExportVo {

    @Excel(name = "日期")
    private String trafficDate;

    @Excel(name = "编号")
    private String platformNumber;

    @Excel(name = "名称")
    private String platformName;

    @Excel(name = "类型")
    private String platformType;

    @Excel(name = "销售额")
    private String saleOrderAmount;

    @Excel(name = "退款额")
    private String retreatOrderAmount;

    @Excel(name = "流量")
    private String traffic;

    @Excel(name = "访客")
    private String visitor;

    @Excel(name = "点击")
    private String click;

    @Excel(name = "加人数")
    private String addPeopleNum;

    @Excel(name = "总人数")
    private String totalPeopleNum;
}
