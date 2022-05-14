package com.run.module.sale.service.impl;

import com.run.module.sale.entity.SaleRetreatOrder;
import com.run.module.sale.mapper.SaleRetreatOrderMapper;
import com.run.module.sale.service.ISaleRetreatOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 退货订单 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-14
 */
@Service
@Primary
public class SaleRetreatOrderServiceImpl extends ServiceImpl<SaleRetreatOrderMapper, SaleRetreatOrder> implements ISaleRetreatOrderService {

}
