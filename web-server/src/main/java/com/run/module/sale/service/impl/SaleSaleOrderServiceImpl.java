package com.run.module.sale.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.run.exception.RunException;
import com.run.module.base.entity.BaseCustomer;
import com.run.module.base.entity.BasePlatformManage;
import com.run.module.base.entity.BaseProduct;
import com.run.module.base.service.IBaseCustomerService;
import com.run.module.base.service.IBasePlatformManageService;
import com.run.module.base.service.IBaseProductService;
import com.run.module.enums.common.StatEnum;
import com.run.module.enums.sale.OrderLineTypeEnum;
import com.run.module.sale.entity.BO.SaleOrderDiscernBo;
import com.run.module.sale.entity.SaleOutOrder;
import com.run.module.sale.entity.SaleOutOrderLine;
import com.run.module.sale.entity.SaleSaleOrder;
import com.run.module.sale.entity.SaleSaleOrderLine;
import com.run.module.sale.mapper.SaleSaleOrderMapper;
import com.run.module.sale.service.ISaleOutOrderService;
import com.run.module.sale.service.ISaleSaleOrderLineService;
import com.run.module.sale.service.ISaleSaleOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.sys.service.ISysBillNoService;
import com.run.utils.OPage;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * <p>
 * 销售订单 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-06
 */
@Service
@Primary
public class SaleSaleOrderServiceImpl extends ServiceImpl<SaleSaleOrderMapper, SaleSaleOrder> implements ISaleSaleOrderService {
    @Autowired
    private ISysBillNoService billNoService;
    @Autowired
    private ISaleSaleOrderLineService saleOrderLineService;
    @Autowired
    private IBasePlatformManageService platformManageService;
    @Autowired
    private IBaseProductService productService;
    @Autowired
    private IBaseCustomerService customerService;
    @Autowired
    private ISaleOutOrderService outOrderService;

    /**
     * 销售订单分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<SaleSaleOrder> page(Map<String, Object> param) {
        LambdaQueryWrapper<SaleSaleOrder> lambda = new QueryWrapper<SaleSaleOrder>().lambda();
        //销售单
        lambda.like(!StrUtil.isEmptyIfStr(param.get("saleOrderNo")), SaleSaleOrder::getSaleOrderNo, param.get("saleOrderNo").toString().trim());
        //客户
        if (!StrUtil.isEmptyIfStr(param.get("customerCode"))) {
            lambda.and(wrapper -> wrapper.like(SaleSaleOrder::getCustomerCode, param.get("customerCode").toString().trim()).or().like(SaleSaleOrder::getCustomerName, param.get("customerCode").toString().trim()));
        }
        lambda.orderByDesc(SaleSaleOrder::getId);
        IPage<SaleSaleOrder> page = this.page(new OPage<SaleSaleOrder>().getPage(param), lambda);
        return page;
    }

    /**
     * 销售主从分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<HashMap<String, Object>> masterPage(Map<String, Object> param) {
        Page<HashMap<String, Object>> page = new OPage<HashMap<String, Object>>().getPage(param);
        page.setRecords(this.getBaseMapper().masterPage(page, param));
        return page;
    }

    /**
     * 添加销售订单
     *
     * @param saleOrder
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleSaleOrder create(SaleSaleOrder saleOrder) {
        createVerify(saleOrder);
        //设置单号
        saleOrder.setSaleOrderNo(billNoService.getCode(SaleSaleOrder.class));
        this.save(saleOrder);
        List<SaleSaleOrderLine> saleOrderLineList = saleOrder.getSaleOrderLineList();
        for (SaleSaleOrderLine saleSaleOrderLine : saleOrderLineList) {
            saleSaleOrderLine.setSaleOrderId(saleOrder.getId());
            saleOrderLineService.save(saleSaleOrderLine);
        }
        return saleOrder;
    }

    /**
     * 识别销售订单
     *
     * @param saleOrderDiscernBo
     * @return
     */
    @SneakyThrows
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleSaleOrder discern(SaleOrderDiscernBo saleOrderDiscernBo) {
        //校验数据
        SaleSaleOrder saleSaleOrder = discernVerify(saleOrderDiscernBo);
        //判断客户是否存在
        customerVerify(saleSaleOrder);
        //设置单号
        saleSaleOrder.setSaleOrderNo(billNoService.getCode(SaleSaleOrder.class));
        //设置状态
        saleSaleOrder.setStat(StatEnum.ONE.getCode());
        //保存
        this.save(saleSaleOrder);
        //保存明细
        List<SaleSaleOrderLine> saleOrderLineList = saleSaleOrder.getSaleOrderLineList();
        for (SaleSaleOrderLine saleSaleOrderLine : saleOrderLineList) {
            saleSaleOrderLine.setSaleOrderId(saleSaleOrder.getId());
            saleOrderLineService.save(saleSaleOrderLine);
        }
        //生成出库单
        // createOutOrder(saleSaleOrder);
        return saleSaleOrder;
    }

    /**
     * 销售单获取
     *
     * @param id
     * @return
     */
    @Override
    public SaleSaleOrder info(Long id) {
        SaleSaleOrder saleOrder = this.getById(id);
        saleOrder.setSaleOrderLineList(saleOrderLineService.lambdaSaleOrderLine(id));
        return saleOrder;
    }

    /**
     * 销售单修改
     *
     * @param saleOrder
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleSaleOrder update(SaleSaleOrder saleOrder) {
        //校验数据
        updateVerify(saleOrder);
        //修改主表
        this.updateById(saleOrder);
        //修改明细
        saleOrderLineService.updateSaleOrderLine(saleOrder);
        //修改对应对应出库单
        //saleUpdateOut(saleOrder);
        return saleOrder;
    }

    /**
     * 销售单删除
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        //校验数据
        deleteVerify(id);
        //删除主表
        this.removeById(id);
        //删除明细
        saleOrderLineService.deleteSaleOrderLine(id);
        //删除出库单
        outOrderService.saleDeleteOut(id);
        return true;
    }

    /**
     * 提交
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean submit(Long id) {
        SaleSaleOrder saleOrder = this.getById(id);
        //校验数据
        submitVerify(saleOrder);
        //状态
        saleOrder.setStat(StatEnum.THREE.getCode());
        //更新数据
        this.updateById(saleOrder);
        return true;
    }

    /**
     * 审核
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean confirm(Long id) {
        SaleSaleOrder saleOrder = this.getById(id);
        //校验数据
        confirmVerify(saleOrder);
        //设置状态
        saleOrder.setStat(StatEnum.FIVE.getCode());
        //更新销售订单
        this.updateById(saleOrder);
        //生产出库单
        createOutOrder(saleOrder);
        return false;
    }

    /*******************************************************************************私有方法********************************/

    /**
     * 添加校验
     *
     * @param saleOrder
     * @return
     */
    private boolean createVerify(SaleSaleOrder saleOrder) {
        //判断客户是否为空
        if (saleOrder.getCustomerName() == null) {
            throw new RunException(String.format("客户不能为空"));
        }
        //判断明细是否为空
        List<SaleSaleOrderLine> saleOrderLineList = saleOrder.getSaleOrderLineList();
        if (CollectionUtils.isNotEmpty(saleOrderLineList)) {
            for (SaleSaleOrderLine saleSaleOrderLine : saleOrderLineList) {
                //判断数量是否为空
                if (saleSaleOrderLine.getSaleOrderNum() == null) {
                    throw new RunException(String.format("数量不能为空"));
                }
            }
        } else {
            throw new RunException(String.format("明细不能为空"));
        }
        return true;
    }

    /**
     * 更新校验
     *
     * @param saleOrder
     * @return
     */
    private boolean updateVerify(SaleSaleOrder saleOrder) {
        //判断客户是否为空
        if (saleOrder.getCustomerName() == null) {
            throw new RunException(String.format("客户不能为空"));
        }
        //判断明细是否为空
        List<SaleSaleOrderLine> saleOrderLineList = saleOrder.getSaleOrderLineList();
        if (CollectionUtils.isNotEmpty(saleOrderLineList)) {
            for (SaleSaleOrderLine saleSaleOrderLine : saleOrderLineList) {
                //判断数量是否为空
                if (saleSaleOrderLine.getSaleOrderNum() == null) {
                    throw new RunException(String.format("数量不能为空"));
                }
            }
        } else {
            throw new RunException(String.format("明细不能为空"));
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
        SaleSaleOrder saleOrder = this.getById(id);
        if (saleOrder == null) {
            throw new RunException(String.format("当前订单已被其他用户删除"));
        }
        return true;
    }

    /**
     * 提交校验
     *
     * @param saleOrder
     * @return
     */
    private boolean submitVerify(SaleSaleOrder saleOrder) {

        if (saleOrder == null) {
            throw new RunException(String.format("当前订单已被其他用户删除"));
        }
        if (!StatEnum.ONE.getCode().equals(saleOrder.getStat())) {
            throw new RunException(String.format("当前订单不为制单状态，不可提交"));
        }
        return true;
    }

    /**
     * 审核校验
     *
     * @param saleOrder
     * @return
     */
    private boolean confirmVerify(SaleSaleOrder saleOrder) {
        //判断是否为空
        if (saleOrder == null) {
            throw new RunException(String.format("当前订单已被其他用户删除"));
        }
        //判断状态是否为待审核状态
        if (!StatEnum.THREE.getCode().equals(saleOrder.getStat())) {
            throw new RunException(String.format("当前订单不为待审核状态，不可审核"));
        }
        return true;
    }


    /**
     * 自动识别数据校验
     *
     * @param saleOrderDiscernBo
     * @return
     */
    private SaleSaleOrder discernVerify(SaleOrderDiscernBo saleOrderDiscernBo) throws ParseException {
        SaleSaleOrder saleOrder = new SaleSaleOrder();
        List<SaleSaleOrderLine> saleOrderLineList = new ArrayList<>();
        String discern = saleOrderDiscernBo.getDiscern();
        if (StrUtil.isEmptyIfStr(discern)) {
            throw new RunException(String.format("数据不能为空"));
        }
        //切割数据校验数据
        String[] discernSplit = discern.split("\n");
        if (discernSplit.length < 3) {
            throw new RunException(String.format("输入的数据格式不正确"));
        }
        //获取第一行信息
        String platform = discernSplit[0];
        //对第一行数据进行切割
        String[] platformMessage = platform.split(" ");
        if (platformMessage.length != 3) {
            throw new RunException(String.format("第一行数据需包含日期、平台名称、金额"));
        }
        //获取当前年
        String year = new SimpleDateFormat("yyyy").format(new Date());
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
        //日期
        saleOrder.setSaleOrderDate(format.parse(year + platformMessage[0]));
        //平台账号
        LambdaQueryWrapper<BasePlatformManage> platformLambda = new QueryWrapper<BasePlatformManage>().lambda();
        platformLambda.eq(BasePlatformManage::getPlatformNumber, platformMessage[1]);
        List<BasePlatformManage> platformList = platformManageService.list(platformLambda);
        if (CollectionUtils.isEmpty(platformList)) {
            throw new RunException(String.format("平台编号[%s]在系统中不存在", platformMessage[1]));
        }
        saleOrder.setPlatformId(platformList.get(0).getId());
        saleOrder.setPlatformName(platformList.get(0).getPlatformName());
        //金额
        saleOrder.setSaleOrderAmount(new BigDecimal(platformMessage[2]));
        //客户
        //获取最后一行数据
        String customer = discernSplit[discernSplit.length - 1];
        String[] customerMessage = customer.split(",");
        if (customerMessage.length != 3) {
            throw new RunException(String.format("物流信息格式不正常"));
        }
        saleOrder.setCustomerName(customerMessage[0]);
        saleOrder.setCustomerMobile(Long.parseLong(customerMessage[1]));
        saleOrder.setCustomerAddress(customerMessage[2]);
        //获取产品明细信息
        for (int i = 1; i < discernSplit.length - 1; i++) {
            SaleSaleOrderLine saleOrderLines = new SaleSaleOrderLine();
            String[] saleOrderLine = discernSplit[i].split(" ");
            if (saleOrderLine.length < 2) {
                throw new RunException(String.format("第%s行产品格式不正常", i + 1));
            }
            LambdaQueryWrapper<BaseProduct> productLambda = new QueryWrapper<BaseProduct>().lambda();
            productLambda.and(wrapper -> wrapper.eq(BaseProduct::getProductCode, saleOrderLine[0]).or().eq(BaseProduct::getProductName, saleOrderLine[0]));
            List<BaseProduct> productList = productService.list(productLambda);
            if (CollectionUtils.isEmpty(productList)) {
                throw new RunException(String.format("产品[%s]在系统中不存在", saleOrderLine[0]));
            }
            //产品编码
            saleOrderLines.setProductId(productList.get(0).getId());
            saleOrderLines.setProductCode(productList.get(0).getProductCode());
            saleOrderLines.setProductName(productList.get(0).getProductName());
            saleOrderLines.setUnit(productList.get(0).getUnit());
            saleOrderLines.setSpecs(productList.get(0).getSpecs());

            //数量
            saleOrderLines.setSaleOrderNum(new BigDecimal(saleOrderLine[1]));
            //类型
            if (saleOrderLine.length > 2 && "补发".equals(saleOrderLine[2])) {
                saleOrderLines.setOrderLineType(OrderLineTypeEnum.REISSUE.getCode());
            } else {
                saleOrderLines.setOrderLineType(OrderLineTypeEnum.NORMAL.getCode());
            }
            saleOrderLineList.add(saleOrderLines);
        }
        saleOrder.setSaleOrderLineList(saleOrderLineList);
        return saleOrder;
    }

    /**
     * 客户信息验证
     *
     * @param saleOrder
     * @return
     */
    private boolean customerVerify(SaleSaleOrder saleOrder) {
        LambdaQueryWrapper<BaseCustomer> customerLambda = new QueryWrapper<BaseCustomer>().lambda();
        customerLambda.eq(BaseCustomer::getCustomerName, saleOrder.getCustomerName());
        List<BaseCustomer> customerList = customerService.list(customerLambda);
        //当前客户已经存在，获取客户ID到订单；当前客户不存在保存客户到客户表
        if (CollectionUtils.isNotEmpty(customerList)) {
            saleOrder.setCustomerId(customerList.get(0).getId());
        } else {
            BaseCustomer customer = new BaseCustomer();
            customer.setCustomerName(saleOrder.getCustomerName());
            customer.setMobile(saleOrder.getCustomerMobile());
            customer.setAddress(saleOrder.getCustomerAddress());
            //保存数据
            BaseCustomer baseCustomer = customerService.create(customer);
            saleOrder.setCustomerId(baseCustomer.getId());
        }
        return true;
    }

    /**
     * 生产出库订单
     *
     * @param saleOrder
     * @return
     */
    private boolean createOutOrder(SaleSaleOrder saleOrder) {
        //创建出库主表对象
        SaleOutOrder outOrder = new SaleOutOrder();
        //创建出库明细集合
        List<SaleOutOrderLine> outOrderLines = new ArrayList<>();
        //复制销售订单主表数据到出库订单主表
        BeanUtil.copyProperties(saleOrder, outOrder);
        //设置出库单上销售订单id
        outOrder.setSaleOrderId(saleOrder.getId());
        //设置出库单上销售订单号
        outOrder.setSaleOrderNo(saleOrder.getSaleOrderNo());
        //获取销售订单明细集合
        List<SaleSaleOrderLine> orderLineList = saleOrder.getSaleOrderLineList();
        //循环销售订单明细集合
        for (SaleSaleOrderLine saleOrderLine : orderLineList) {
            //创建出库明细对象
            SaleOutOrderLine outOrderLine = new SaleOutOrderLine();
            //复制销售明细数据到出库明细对象
            BeanUtil.copyProperties(saleOrderLine, outOrderLine);
            //设置出库明细对应销售明细ID
            outOrderLine.setSaleOrderLineId(saleOrderLine.getId());
            //把对象添加到集合
            outOrderLines.add(outOrderLine);
        }
        //把明细集合添加到主表对象中
        outOrder.setSaleOutOrderLineList(outOrderLines);
        //调用出库单添加方法创建出库单
        outOrderService.create(outOrder);
        return true;
    }

    /**
     * 修改销售订单同时出库订单
     *
     * @param saleOrder
     * @return
     */
    private boolean saleUpdateOut(SaleSaleOrder saleOrder) {
        //创建出库主表对象
        SaleOutOrder outOrder = new SaleOutOrder();
        //创建出库明细集合
        List<SaleOutOrderLine> outOrderLines = new ArrayList<>();
        //复制销售订单主表数据到出库订单主表
        BeanUtil.copyProperties(saleOrder, outOrder);
        //设置出库单上销售订单id
        outOrder.setSaleOrderId(saleOrder.getId());
        //设置出库单上销售订单号
        outOrder.setSaleOrderNo(saleOrder.getSaleOrderNo());
        //获取销售订单明细集合
        List<SaleSaleOrderLine> orderLineList = saleOrder.getSaleOrderLineList();
        //循环销售订单明细集合
        for (SaleSaleOrderLine saleOrderLine : orderLineList) {
            //创建出库明细对象
            SaleOutOrderLine outOrderLine = new SaleOutOrderLine();
            //复制销售明细数据到出库明细对象
            BeanUtil.copyProperties(saleOrderLine, outOrderLine);
            //设置出库明细对应销售明细ID
            outOrderLine.setSaleOrderLineId(saleOrderLine.getId());
            //把对象添加到集合
            outOrderLines.add(outOrderLine);
        }
        //把明细集合添加到主表对象中
        outOrder.setSaleOutOrderLineList(outOrderLines);
        //调用出库单 销售单修改出库单方法
        outOrderService.saleUpdateOut(outOrder);
        return true;
    }
}
