package com.ose.module.sys.model.vo;


import lombok.Data;

import java.util.List;
@Data
public class SystemDictionaryVo {

    /**
     * 主键ID
     */
    private String id;

    /**
     * 字典值
     */
    private String key;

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
     * 下级字典
     */
    private List<SystemDictionaryVo> children;

}
