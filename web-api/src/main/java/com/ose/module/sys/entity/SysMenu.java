package com.ose.module.sys.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

import lombok.Data;

/**
 * <p>
 * 系统菜单表
 * </p>
 *
 * @author Jrun
 * @since 2022-02-23
 */
@Data
@TableName("sys_menu")
public class SysMenu implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private String id;

    /**
     * 标题
     */
    private String label;

    /**
     * 副标题
     */
    private String subtitle;

    /**
     * 类型
     */
    private Integer type;

    /**
     * 路径
     */
    private String path;

    /**
     * 权限码
     */
    private String auto;

    /**
     * 打开方式
     */
    private Integer opentype;

    /**
     * 是否有效
     */
    private Long isValid;

    /**
     * 父级ID
     */
    private String parentId;

    /**
     * 创建人ID
     */
    private String createId;

    /**
     * 创建人姓名
     */
    private String createBy;

    /**
     * 创建时间
     */
    private Date createDate;

    /**
     * 修改人ID
     */
    private String updateId;

    /**
     * 修改人
     */
    private String updateBy;

    /**
     * 修改时间
     */
    private Date updateDate;

}
