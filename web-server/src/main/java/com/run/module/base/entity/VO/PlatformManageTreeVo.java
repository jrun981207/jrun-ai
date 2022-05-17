package com.run.module.base.entity.VO;

import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;


/**
 * <p>
 * 系统菜单表
 * </p>
 *
 * @author Jrun
 * @since 2022-03-13
 */
@Getter
@Setter
@ToString
public class PlatformManageTreeVo extends BeanEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 下拉选择key
     */
    private Long key;

    /**
     * 下拉选择label
     */
    private String label;

    /**
     * 组织ID
     */
    private Long tenantId;

    /**
     * 平台
     */
    private String platform;

    /**
     * 编号
     */
    private String platformAccount;

    /**
     * 名称
     */
    private String platformName;

    /**
     * 手机号
     */
    private Long mobile;

    /**
     * 失效:0、否 1、是
     */
    private Integer invaild;

    /**
     * 类型:1、线上；2、线下
     */
    private Integer platformType;

    /**
     * 是否存在下级
     */

    private Boolean isLeaf;

    /**
     * 上级ID
     */
    private Long parentId;

    /**
     * 上级名称
     */
    private String parentName;

    /**
     * 下线菜单集合
     */
    private List<PlatformManageTreeVo> children;
}
