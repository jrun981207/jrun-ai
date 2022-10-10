package com.run.module.sys.entity.VO;

import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;



/**
 * <p>
 * 系统行政区域
 * </p>
 *
 * @author Jrun
 * @since 2022-10-10
 */
@Getter
@Setter
@ToString
public class SysAreaTreeVo extends BeanEntity {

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
     * 城市编码
     */
    private String cityCode;

    /**
     * 区域编码
     */
    private String adCode;

    /**
     * 父级ID
     */
    private Long parentId;
    /**
     * 行政区域名称
     */
    private String name;

    /**
     * 行政区边界坐标点
     */
    private String polyLine;

    /**
     * 区域中心点
     */
    private String center;

    /**
     * 行政区域级别
     */
    private String level;

    /**
     * 是否不为叶子节点
     */
    private Boolean isLeaf;

}
