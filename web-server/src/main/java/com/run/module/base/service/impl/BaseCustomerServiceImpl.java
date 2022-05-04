package com.run.module.base.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.exception.RunException;
import com.run.module.base.entity.BaseCustomer;
import com.run.module.base.entity.BaseProduct;
import com.run.module.base.mapper.BaseCustomerMapper;
import com.run.module.base.service.IBaseCustomerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * <p>
 * 客户 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Service
@Primary
public class BaseCustomerServiceImpl extends ServiceImpl<BaseCustomerMapper, BaseCustomer> implements IBaseCustomerService {

    @Override
    public IPage<BaseCustomer> page(Map<String, Object> param) {
        LambdaQueryWrapper<BaseCustomer> lambda = new QueryWrapper<BaseCustomer>().lambda();
        //产品
        lambda.like(!StrUtil.isEmptyIfStr(param.get("customerCode")), BaseCustomer::getCustomerCode, param.get("customerCode").toString().trim());
        IPage<BaseCustomer> page = this.page(new OPage<BaseCustomer>().getPage(param), lambda);
        return page;
    }

    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseCustomer create(BaseCustomer customer) {
        //验证数据
        createVerify(customer);
        this.save(customer);
        return customer;
    }

    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseCustomer update(BaseCustomer customer) {
        this.updateById(customer);
        return customer;
    }

    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        //删除数据
        this.removeById(id);
        return true;
    }

    /*****************************************************私有方法********************************************/

    /**
     * 创建校验
     *
     * @param customer
     * @return
     */
    private boolean createVerify(BaseCustomer customer) {

        return true;
    }
}
