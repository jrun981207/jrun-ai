package com.run.module.sale.entity.BO;

import com.run.bean.BeanEntity;
import lombok.Getter;

@Getter
public class SaleOrderDiscernBo extends BeanEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 识别值
     */
    private String discern;
}
