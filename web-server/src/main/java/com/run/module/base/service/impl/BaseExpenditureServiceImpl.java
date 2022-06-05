package com.run.module.base.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.exception.RunException;
import com.run.module.base.entity.BaseExpenditure;
import com.run.module.base.mapper.BaseExpenditureMapper;
import com.run.module.base.service.IBaseExpenditureService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.sys.service.ISysBillNoService;
import com.run.utils.OPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * <p>
 * 支出 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-20
 */
@Service
@Primary
public class BaseExpenditureServiceImpl extends ServiceImpl<BaseExpenditureMapper, BaseExpenditure> implements IBaseExpenditureService {
    @Autowired
    private ISysBillNoService billNoService;
    /**
     * 支出分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<BaseExpenditure> page(Map<String, Object> param) {
        LambdaQueryWrapper<BaseExpenditure> lambda = new QueryWrapper<BaseExpenditure>().lambda();
        lambda.orderByDesc(BaseExpenditure::getId);
        IPage<BaseExpenditure> page = this.page(new OPage<BaseExpenditure>().getPage(param), lambda);
        return page;
    }

    /**
     * 支出添加
     *
     * @param expenditure
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseExpenditure create(BaseExpenditure expenditure) {
        //验证数据
        createVerify(expenditure);
        //设置单号
        expenditure.setExpenditureNo(billNoService.getCode(BaseExpenditure.class));
        this.save(expenditure);
        return expenditure;
    }

    /**
     * 支出更新
     *
     * @param expenditure
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public BaseExpenditure update(BaseExpenditure expenditure) {
        //验证数据
        updateVerify(expenditure);
        //修改数据
        this.updateById(expenditure);
        return null;
    }

    /**
     * 支出删除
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

    /********************************************************私有方法**********************************************/


    /**
     * 创建数据校验
     *
     * @param expenditure
     * @return
     */
    private boolean createVerify(BaseExpenditure expenditure) {
        //判断编码是否为空
        if (expenditure.getExpenditureDate() == null) {
            throw new RunException(String.format("日期不能为空"));
        }
        return true;
    }

    /**
     * 修改数据校验
     *
     * @param expenditure
     * @return
     */
    private boolean updateVerify(BaseExpenditure expenditure) {
        //判断支出是否已被删除
        BaseExpenditure baseExpenditure = this.getById(expenditure.getId());
        if (baseExpenditure == null) {
            throw new RunException(String.format("当前有支出已被其他用户删除"));
        }
        //判断编码是否为空
        if (StrUtil.isEmptyIfStr(baseExpenditure.getExpenditureDate())) {
            throw new RunException(String.format("支出编码不能为空"));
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
        BaseExpenditure expenditure = this.getById(id);
        //判断是否为空
        if (expenditure == null) {
            throw new RunException(String.format("当前支出已被其他人删除"));
        }
        return true;
    }
}
