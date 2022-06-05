package com.run.module.base.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.exception.RunException;
import com.run.module.base.entity.BaseProduct;
import com.run.module.base.entity.BaseSupplier;
import com.run.module.base.mapper.BaseSupplierMapper;
import com.run.module.base.service.IBaseSupplierService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.sys.service.ISysBillNoService;
import com.run.utils.OPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 供应商 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-19
 */
@Service
@Primary
public class BaseSupplierServiceImpl extends ServiceImpl<BaseSupplierMapper, BaseSupplier> implements IBaseSupplierService {
    @Autowired
    private ISysBillNoService billNoService;
    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<BaseSupplier> page(Map<String, Object> param) {
        LambdaQueryWrapper<BaseSupplier> lambda = new QueryWrapper<BaseSupplier>().lambda();
        //供应商
        if(!StrUtil.isEmptyIfStr(param.get("supplierCode"))){
            lambda.and(wrapper ->wrapper.like(BaseSupplier::getSupplierCode, param.get("supplierCode").toString().trim()).or().like(BaseSupplier::getSupplierName, param.get("supplierCode").toString().trim()));
        }
        lambda.orderByDesc(BaseSupplier::getId);
        IPage<BaseSupplier> page = this.page(new OPage<BaseSupplier>().getPage(param), lambda);
        return page;
    }

    /**
     * 供应商添加
     *
     * @param supplier
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseSupplier create(BaseSupplier supplier) {
        //验证数据
        createVerify(supplier);
        //设置单号
        supplier.setSupplierCode(billNoService.getCode(BaseSupplier.class));
        //保存数据
        this.save(supplier);
        return supplier;
    }

    /**
     * 供应商修改
     *
     * @param supplier
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseSupplier update(BaseSupplier supplier) {
        //修改校验
        updateVerify(supplier);
        //修改数据
        this.updateById(supplier);
        return supplier;
    }

    /**
     * 供应商删除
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

    /*****************************************************私有方法********************************************/

    /**
     * 创建校验
     *
     * @param supplier
     * @return
     */
    private boolean createVerify(BaseSupplier supplier) {
        //供应商名称不能重复
        LambdaQueryWrapper<BaseSupplier> lambda = new QueryWrapper<BaseSupplier>().lambda();
        lambda.eq(BaseSupplier::getSupplierCode, supplier.getSupplierCode());
        List<BaseSupplier> suppliers = this.list(lambda);
        if (CollectionUtils.isNotEmpty(suppliers)) {
            throw new RunException(String.format("供应商[%s]在系统中已存在", supplier.getSupplierName()));
        }
        return true;
    }

    /**
     * 修改校验
     *
     * @param supplier
     * @return
     */
    private boolean updateVerify(BaseSupplier supplier) {
        //判断当前数据行是否存在
        BaseSupplier baseSupplier = this.getById(supplier.getId());
        if (baseSupplier == null) {
            throw new RunException(String.format("供应商[%s]已被删除", supplier.getSupplierName()));
        }
        //供应商名称不能重复
        LambdaQueryWrapper<BaseSupplier> lambda = new QueryWrapper<BaseSupplier>().lambda();
        //供应商名称
        lambda.eq(BaseSupplier::getSupplierName, supplier.getSupplierName());
        //不为当前供应商数据
        lambda.ne(BaseSupplier::getId, supplier.getId());
        List<BaseSupplier> supplierList = this.list(lambda);
        if (CollectionUtils.isNotEmpty(supplierList)) {
            throw new RunException(String.format("供应商[%s]在系统中已存在", supplier.getSupplierName()));
        }
        return true;
    }

    /**
     * 删除校验
     * @param id
     * @return
     */
    private boolean deleteVerify(Long id){
        BaseSupplier supplier = this.getById(id);
        if(supplier == null){
            throw new RunException(String.format("当前供应商已被其他用户删除"));
        }
        return true;
    }

}
