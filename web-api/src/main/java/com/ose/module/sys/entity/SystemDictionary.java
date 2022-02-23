package com.ose.module.sys.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 系统数据字典
 * </p>
 *
 * @author astupidcoder
 * @since 2022-02-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SystemDictionary extends Model {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private String id;

    /**
     * 组织ID
     */
    private Long tissue;

    /**
     * 字典值
     */
    private String value;

    /**
     * 字典名称
     */
    private String label;

    /**
     * 字典类型
     */
    private Integer type;

    /**
     * 字典排序
     */
    private Integer sort;

    /**
     * 状态
     */
    private Integer stat;

    /**
     * 父级ID
     */
    private String fatherId;

    /**
     * 创建人ID
     */
    private String createId;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 创建时间
     */
    @JsonFormat( pattern="yyyy-MM-dd HH:mm:ss")
    private Date createDate;

    /**
     * 更新人ID
     */
    private String updateId;

    /**
     * 更新人
     */
    private String updateBy;

    /**
     * 更新时间
     */
    private Date updateDate;


}
