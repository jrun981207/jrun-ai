package com.run.module.tool.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.run.bean.BeanEntity;
import java.util.Date;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 问题列表
 * </p>
 *
 * @author Jrun
 * @since 2022-03-22
 */
@Getter
@Setter
@TableName("tool_problem")
public class ToolProblem extends BeanEntity {

    /**
     * 租户ID
     */
    private Long tenantId;

    /**
     * 菜单ID
     */
    private Long menuId;

    /**
     * 问题描述
     */
    private String describe;

    /**
     * 问题状态
     */
    private Long problemType;

    /**
     * 处理人ID
     */
    private String handlerId;

    /**
     * 处理人
     */
    private String handler;

    /**
     * 处理时间
     */
    private Date handleDate;


}
