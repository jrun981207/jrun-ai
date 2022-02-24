package com.ose.module.sys.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;
import java.util.List;

@Data
public class SysMenuVo {
    /**
     * 主键ID
     */
    private String id;

    /**
     * Key
     */
    private String Key;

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
     * 打开方式
     */
    private String auth;

    /**
     * 是否有效
     */
    private Integer isValid;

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
    @JsonFormat( pattern="yyyy-MM-dd HH:mm:ss")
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
    @JsonFormat( pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateDate;

    /**
     * 下级菜单
     */
    private List<SysMenuVo> children;
}
