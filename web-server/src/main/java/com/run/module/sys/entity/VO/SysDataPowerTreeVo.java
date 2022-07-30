package com.run.module.sys.entity.VO;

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
 * @since 2022-06-17
 */
@Getter
@Setter
@ToString
public class SysDataPowerTreeVo {

    private static final long serialVersionUID = 1L;

    /**
     * 下拉选择key
     */
    private Long key;

    /**
     * 下拉选择label
     */
    private String label;

}
