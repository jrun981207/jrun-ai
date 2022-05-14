package com.run.module.sale.service.impl;

import com.run.module.sale.entity.SaleRetreatOrderLine;
import com.run.module.sale.mapper.SaleRetreatOrderLineMapper;
import com.run.module.sale.service.ISaleRetreatOrderLineService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 退货订单明细 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-14
 */
@Service
@Primary
public class SaleRetreatOrderLineServiceImpl extends ServiceImpl<SaleRetreatOrderLineMapper, SaleRetreatOrderLine> implements ISaleRetreatOrderLineService {

}
