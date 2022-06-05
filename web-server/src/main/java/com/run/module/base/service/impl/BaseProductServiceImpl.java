package com.run.module.base.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.run.exception.RunException;
import com.run.module.base.entity.BaseExpenditure;
import com.run.module.base.entity.BasePlatformManage;
import com.run.module.base.entity.BaseProduct;
import com.run.module.base.entity.Import.ProductImport;
import com.run.module.base.mapper.BaseProductMapper;
import com.run.module.base.service.IBaseProductService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.BeanCopyUtil;
import com.run.utils.OPage;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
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

    /**
     * 产品分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<BaseProduct> page(Map<String, Object> param) {
        LambdaQueryWrapper<BaseProduct> lambda = new QueryWrapper<BaseProduct>().lambda();
        //产品
        lambda.like(!StrUtil.isEmptyIfStr(param.get("productCode")), BaseProduct::getProductCode, param.get("productCode").toString().trim());
        lambda.orderByDesc(BaseProduct::getId);
        IPage<BaseProduct> page = this.page(new OPage<BaseProduct>().getPage(param), lambda);
        return page;
    }

    /**
     * 产品添加
     *
     * @param product
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseProduct create(BaseProduct product) {
        //验证数据
        createVerify(product);
        this.save(product);
        return product;
    }

    /**
     * 产品更新
     *
     * @param product
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseProduct update(BaseProduct product) {
        //验证数据
        updateVerify(product);
        //修改数据
        this.updateById(product);
        return null;
    }

    /**
     * 产品删除
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        //验证数据
        deleteVerify(id);
        this.removeById(id);
        return true;
    }

    /**
     * 产品导入
     *
     * @param productImportList
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean importProduct(List<ProductImport> productImportList) {
        if (CollectionUtils.isNotEmpty(productImportList)) {
            //循环导入数据
            for (ProductImport productImport : productImportList) {
                //保存数据
                this.save(BeanCopyUtil.properties(productImport, BaseProduct.class));
            }
        }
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
        //判断编码是否为空
        if (StrUtil.isEmptyIfStr(product.getProductCode())) {
            throw new RunException(String.format("产品编码不能为空"));
        }
        //判断名称是否为空
        if (StrUtil.isEmptyIfStr(product.getProductName())) {
            throw new RunException(String.format("产品名称不能为空"));
        }
        //判断产品编码或者名称是否重复
        LambdaQueryWrapper<BaseProduct> lambda = new QueryWrapper<BaseProduct>().lambda();
        lambda.and(wrapper -> wrapper.eq(BaseProduct::getProductCode, product.getProductCode()).or().eq(BaseProduct::getProductName, product.getProductName()));
        List<BaseProduct> productList = this.list(lambda);
        if (CollectionUtils.isNotEmpty(productList)) {
            throw new RunException(String.format("产品编码[%s]或者产品名称[%s]已存在", product.getProductCode(), product.getProductName()));
        }
        return true;
    }

    /**
     * 修改数据校验
     *
     * @param product
     * @return
     */
    private boolean updateVerify(BaseProduct product) {
        //判断产品是否已被删除
        BaseProduct baseProduct = this.getById(product.getId());
        if (baseProduct == null) {
            throw new RunException(String.format("当前有产品已被其他用户删除"));
        }
        //判断编码是否为空
        if (StrUtil.isEmptyIfStr(product.getProductCode())) {
            throw new RunException(String.format("产品编码不能为空"));
        }
        //判断名称是否为空
        if (StrUtil.isEmptyIfStr(product.getProductName())) {
            throw new RunException(String.format("产品名称不能为空"));
        }
        //判断产品编码或者名称是否重复
        LambdaQueryWrapper<BaseProduct> lambda = new QueryWrapper<BaseProduct>().lambda();
        lambda.and(wrapper -> wrapper.eq(BaseProduct::getProductCode, product.getProductCode()).or().eq(BaseProduct::getProductName, product.getProductName()));
        lambda.ne(BaseProduct::getId, product.getId());
        List<BaseProduct> productList = this.list(lambda);
        if (CollectionUtils.isNotEmpty(productList)) {
            throw new RunException(String.format("产品编码[%s]或者产品名称[%s]已存在", product.getProductCode(), product.getProductName()));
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
        BaseProduct product = this.getById(id);
        //判断是否为空
        if (product == null) {
            throw new RunException(String.format("当前产品已被其他人删除"));
        }
        return true;
    }
}
