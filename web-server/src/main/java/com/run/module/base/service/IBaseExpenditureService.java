package com.run.module.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.module.base.entity.BaseCustomer;
import com.run.module.base.entity.BaseExpenditure;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * <p>
 * 支出 服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-20
 */
public interface IBaseExpenditureService extends IService<BaseExpenditure> {
    /**
     * 支出分页查询
     * @param param
     * @return
     */
    IPage<BaseExpenditure> page(Map<String,Object> param);


    /**
     * 创建支出
     * @param expenditure
     * @return
     */
    BaseExpenditure create(BaseExpenditure expenditure);

    /**
     * 更新支出
     * @param expenditure
     * @return
     */
    BaseExpenditure update(BaseExpenditure expenditure);

    /**
     * 删除数据
     * @param id
     * @return
     */
    boolean delete(Long id);
}
