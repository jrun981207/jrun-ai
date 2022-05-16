package com.run.module.sys.service.impl;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.run.exception.RunException;
import com.run.module.base.entity.BasePlatformManage;
import com.run.module.sale.entity.SaleSaleOrder;
import com.run.module.sys.entity.SysBillNo;
import com.run.module.sys.mapper.SysBillNoMapper;
import com.run.module.sys.service.ISysBillNoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/**
 * <p>
 * 单号表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-08
 */
@Service
@Primary
public class SysBillNoServiceImpl extends ServiceImpl<SysBillNoMapper, SysBillNo> implements ISysBillNoService {

    @Autowired
    private RedisTemplate redisTemplate;

    @Override
    @Transactional(rollbackFor = RunException.class)
    public synchronized String getCode(Class<?> cls) {
        //获取表名
        TableName table = cls.getAnnotation(TableName.class);
        String tableName = table.value();
        //添加行锁
        getBaseMapper().billNoRowLock(tableName);
        //从缓存中获取数据
        SysBillNo billNo = (SysBillNo) redisTemplate.opsForValue().get("sys:bill:" + tableName);
        if (billNo == null) {
            LambdaQueryWrapper<SysBillNo> lambda = new QueryWrapper<SysBillNo>().lambda();
            lambda.eq(SysBillNo::getTableName, tableName);
            billNo = this.getOne(lambda);
        }
        if (billNo == null) {
            throw new RunException(String.format("未配置订单编号"));
        }
        String systemDay = new SimpleDateFormat("yyMMdd").format(new Date(System.currentTimeMillis()));
        //判断日期是否为当前日期
        if (!systemDay.equals(billNo.getNowDate())) {
            billNo.setNowDate(systemDay);
            billNo.setEnxtNumber(BigDecimal.ONE);
        }
        //前缀
        String prefix = billNo.getPrefix();
        //长度
        Long serialLength = billNo.getSerialLength();
        //
        String code = (prefix + "" + systemDay + "" + String.format("%0" + serialLength + "d", billNo.getEnxtNumber().intValue()));
        billNo.setEnxtNumber(billNo.getEnxtNumber().add(BigDecimal.ONE));
        //保存到数据
        this.updateById(billNo);
        //保存到redis
        redisTemplate.opsForValue().set("sys:bill:" + tableName, billNo);
        return code;
    }

    /**
     * 分布查询
     * @param param
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public IPage<SysBillNo> page(Map<String, Object> param) {
        LambdaQueryWrapper<SysBillNo> lambda = new QueryWrapper<SysBillNo>().lambda();
        IPage<SysBillNo> page = this.page(new OPage<SysBillNo>().getPage(param), lambda);
        return page;
    }

    /**
     * 创建订单号
     * @param billNo
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysBillNo create(SysBillNo billNo) {
        this.save(billNo);
        return billNo;
    }

    /**
     * 修改订单号
     * @param billNo
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysBillNo update(SysBillNo billNo) {
        this.updateById(billNo);
        return billNo;
    }

    /**
     * 删除订单号
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        this.removeById(id);
        return true;
    }
}
