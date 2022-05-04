package com.run.module.base.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.exception.RunException;
import com.run.module.base.entity.BasePlatformManage;
import com.run.module.base.entity.BaseProduct;
import com.run.module.base.mapper.BaseProductMapper;
import com.run.module.base.service.IBaseProductService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * <p>
 * 产品 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-03
 */
@Service
@Primary
public class BaseProductServiceImpl extends ServiceImpl<BaseProductMapper, BaseProduct> implements IBaseProductService {

    @Override
    public IPage<BaseProduct> page(Map<String, Object> param) {
        LambdaQueryWrapper<BaseProduct> lambda = new QueryWrapper<BaseProduct>().lambda();
        //产品
        lambda.like(!StrUtil.isEmptyIfStr(param.get("productCode")), BaseProduct::getProductCode, param.get("productCode").toString().trim());
        IPage<BaseProduct> page = this.page(new OPage<BaseProduct>().getPage(param), lambda);
        return page;
    }

    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseProduct create(BaseProduct product) {
        //验证数据
        createVerify(product);
        this.save(product);
        return product;
    }

    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseProduct update(BaseProduct product) {
        //验证数据
        updateVerify(product);
        this.updateById(product);
        return null;
    }

    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        this.removeById(id);
        return true;
    }

    /********************************************************私有方法**********************************************/


    /**
     * 创建数据校验
     *
     * @param product
     * @return
     */
    private boolean createVerify(BaseProduct product) {
        return true;
    }

    /**
     * 修改数据校验
     *
     * @param product
     * @return
     */
    private boolean updateVerify(BaseProduct product) {

        return true;
    }
}
