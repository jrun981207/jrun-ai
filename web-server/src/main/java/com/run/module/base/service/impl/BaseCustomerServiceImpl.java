package com.run.module.base.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.run.exception.RunException;
import com.run.module.base.entity.BaseCustomer;
import com.run.module.base.mapper.BaseCustomerMapper;
import com.run.module.base.service.IBaseCustomerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.sys.service.ISysBillNoService;
import com.run.utils.OPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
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
    @Autowired
    private ISysBillNoService billNoService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<BaseCustomer> page(Map<String, Object> param) {
        LambdaQueryWrapper<BaseCustomer> lambda = new QueryWrapper<BaseCustomer>().lambda();
        //客户
        if (!StrUtil.isEmptyIfStr(param.get("customerCode"))) {
            lambda.and(wrapper -> wrapper.like(BaseCustomer::getCustomerCode, param.get("customerCode").toString().trim()).or().like(BaseCustomer::getCustomerName, param.get("customerCode").toString().trim()));
        }
        //排序
        lambda.orderByDesc(BaseCustomer::getId);
        IPage<BaseCustomer> page = this.page(new OPage<BaseCustomer>().getPage(param), lambda);
        return page;
    }

    /**
     * 客户添加
     *
     * @param customer
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseCustomer create(BaseCustomer customer) {
        //验证数据
        createVerify(customer);
        //设置单号
        customer.setCustomerCode(billNoService.getCode(BaseCustomer.class));
        //保存数据
        this.save(customer);
        return customer;
    }

    /**
     * 客户修改
     *
     * @param customer
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseCustomer update(BaseCustomer customer) {
        //修改校验
        updateVerify(customer);
        //修改数据
        this.updateById(customer);
        return customer;
    }

    /**
     * 客户删除
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        //校验数据
        deleteVerify(id);
        //删除数据
        this.removeById(id);
        return true;
    }

    /**
     * 客户报表分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<HashMap<String, Object>> pageCustomerReport(Map<String, Object> param) {
        Page<HashMap<String, Object>> page = new OPage<HashMap<String, Object>>().getPage(param);
        page.setRecords(this.getBaseMapper().customerReport(page, param));
        return page;
    }

    /**
     * 客户订单分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<HashMap<String, Object>> pageCustomerOrderReport(Map<String, Object> param) {
        Page<HashMap<String, Object>> page = new OPage<HashMap<String, Object>>().getPage(param);
        page.setRecords(this.getBaseMapper().pageCustomerOrderReport(page, param));
        return page;
    }

    /**
     * 客户订单明细分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<HashMap<String, Object>> pageCustomerOrderListReport(Map<String, Object> param) {
        Page<HashMap<String, Object>> page = new OPage<HashMap<String, Object>>().getPage(param);
        page.setRecords(this.getBaseMapper().pageCustomerOrderListReport(page, param));
        return page;
    }

    /*****************************************************私有方法********************************************/

    /**
     * 创建校验
     *
     * @param customer
     * @return
     */
    private boolean createVerify(BaseCustomer customer) {
        //客户名称不能重复
        LambdaQueryWrapper<BaseCustomer> lambda = new QueryWrapper<BaseCustomer>().lambda();
        lambda.eq(BaseCustomer::getCustomerName, customer.getCustomerName());
        List<BaseCustomer> customers = this.list(lambda);
        if (CollectionUtils.isNotEmpty(customers)) {
            throw new RunException(String.format("客户[%s]在系统中已存在", customer.getCustomerName()));
        }
        return true;
    }

    /**
     * 修改校验
     *
     * @param customer
     * @return
     */
    private boolean updateVerify(BaseCustomer customer) {
        //判断当前数据行是否存在
        BaseCustomer baseCustomer = this.getById(customer.getId());
        if (baseCustomer == null) {
            throw new RunException(String.format("客户[%s]已被删除", baseCustomer.getCustomerName()));
        }
        //客户名称不能重复
        LambdaQueryWrapper<BaseCustomer> lambda = new QueryWrapper<BaseCustomer>().lambda();
        //客户名称
        lambda.eq(BaseCustomer::getCustomerName, customer.getCustomerName());
        //不为当前客户数据
        lambda.ne(BaseCustomer::getId, customer.getId());
        List<BaseCustomer> customers = this.list(lambda);
        if (CollectionUtils.isNotEmpty(customers)) {
            throw new RunException(String.format("客户[%s]在系统中已存在", customer.getCustomerName()));
        }
        return true;
    }

    /**
     * 删除校验
     *
     * @param id
     * @return
     */
    private boolean deleteVerify(Long id) {
        BaseCustomer customer = this.getById(id);
        if (customer == null) {
            throw new RunException(String.format("当前客户已被其他用户删除"));
        }
        return true;
    }

}
