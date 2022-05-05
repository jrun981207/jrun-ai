package com.run.module.plan.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.run.bean.BeanEntity;
import java.util.Date;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 入库
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Getter
@Setter
@TableName("plan_in_depot")
public class PlanInDepot extends BeanEntity {

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 入库单号
     */
    private String inDepotNo;

    /**
     * 入库时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date inDepotDate;

    /**
     * 备注
     */
    private String remark;

    /**
     * 状态
     */
    private Integer stat;

    /**
     * 出勤模式时间表
     */
    @TableField(exist = false)
    private List<PlanInDepotLine> planInDepotLineList;

}
