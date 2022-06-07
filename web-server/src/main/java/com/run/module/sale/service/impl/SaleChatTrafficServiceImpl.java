package com.run.module.sale.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.exception.RunException;
import com.run.module.sale.entity.SaleChatTraffic;
import com.run.module.sale.entity.SaleOutOrder;
import com.run.module.sale.entity.SalePlatformTraffic;
import com.run.module.sale.mapper.SaleChatTrafficMapper;
import com.run.module.sale.service.ISaleChatTrafficService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.module.sys.service.ISysBillNoService;
import com.run.utils.OPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 微信流量 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-05-19
 */
@Service
@Primary
public class SaleChatTrafficServiceImpl extends ServiceImpl<SaleChatTrafficMapper, SaleChatTraffic> implements ISaleChatTrafficService {
    @Autowired
    private ISysBillNoService billNoService;

    /**
     * 分页查询
     *
     * @param param
     * @return
     */
    @Override
    public IPage<SaleChatTraffic> page(Map<String, Object> param) {
        LambdaQueryWrapper<SaleChatTraffic> lambda = new QueryWrapper<SaleChatTraffic>().lambda();
        //平台流量号
        lambda.like(!StrUtil.isEmptyIfStr(param.get("platformTrafficNo")), SaleChatTraffic::getChatTrafficNo, param.get("platformTrafficNo").toString().trim());
        //平台
        lambda.like(!StrUtil.isEmptyIfStr(param.get("platform")), SaleChatTraffic::getPlatformName, param.get("platform").toString().trim());
        lambda.orderByDesc(SaleChatTraffic::getId);
        IPage<SaleChatTraffic> page = this.page(new OPage<SaleChatTraffic>().getPage(param), lambda);
        return page;
    }

    /**
     * 添加平台流量
     *
     * @param chatTraffic
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleChatTraffic create(SaleChatTraffic chatTraffic) {
        //校验数据
        createVerify(chatTraffic);
        //设置单号
        chatTraffic.setChatTrafficNo(billNoService.getCode(SalePlatformTraffic.class));
        //保存数据
        this.save(chatTraffic);
        return chatTraffic;
    }

    /**
     * 更新平台流量
     *
     * @param chatTraffic
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SaleChatTraffic update(SaleChatTraffic chatTraffic) {
        //校验数据
        updateVerify(chatTraffic);
        //更新数据
        this.updateById(chatTraffic);
        return chatTraffic;
    }

    /**
     * 删除平台流量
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

    /********************************************************************私有方法****************************************************************/

    /**
     * 添加校验数据
     *
     * @param chatTraffic
     * @return
     */
    private boolean createVerify(SaleChatTraffic chatTraffic) {
        BigDecimal totalPeopleNum = BigDecimal.ZERO;
        //判断日期是否为空
        if (chatTraffic.getChatTrafficDate() == null) {
            throw new RunException(String.format("日期不能为空"));
        }
        //判断平台是否为空
        if (StrUtil.isEmptyIfStr(chatTraffic.getPlatformName())) {
            throw new RunException(String.format("平台不能为空，请选择"));
        }
        //查询本平台前一天的总人数
        LambdaQueryWrapper<SaleChatTraffic> chatTrafficLambda = new QueryWrapper<SaleChatTraffic>().lambda().eq(SaleChatTraffic::getPlatformId, chatTraffic.getPlatformId()).orderByDesc(SaleChatTraffic::getChatTrafficDate);
        List<SaleChatTraffic> list = this.list(chatTrafficLambda);
        if(CollectionUtils.isNotEmpty(list)){
            //判断订单输入日期是否大于已经存在的最大日期
            SaleChatTraffic saleChatTraffic = list.get(0);
            if(saleChatTraffic.getChatTrafficDate().compareTo(chatTraffic.getChatTrafficDate()) >-1){
                throw new RunException(String.format("已记录到[%s] 请记录[%s]以后的数据",saleChatTraffic.getChatTrafficDate(),saleChatTraffic.getChatTrafficDate()));
            }
            totalPeopleNum = list.get(0).getTotalPeopleNum();
        }
        totalPeopleNum = totalPeopleNum.add(chatTraffic.getAddPeopleNum() == null ?BigDecimal.ZERO:chatTraffic.getAddPeopleNum());
        chatTraffic.setTotalPeopleNum(totalPeopleNum);
        return true;
    }

    /**
     * 更新校验数据
     *
     * @param chatTraffic
     * @return
     */
    private boolean updateVerify(SaleChatTraffic chatTraffic) {
        //判断日期是否为空
        if (chatTraffic.getChatTrafficDate() == null) {
            throw new RunException(String.format("日期不能为空"));
        }
        //判断平台是否为空
        if (StrUtil.isEmptyIfStr(chatTraffic.getPlatformName())) {
            throw new RunException(String.format("平台不能为空，请选择"));
        }
        //判断单据是否已补其他人删除
        SaleChatTraffic saleChatTraffic = this.getById(chatTraffic.getId());
        if (saleChatTraffic == null) {
            throw new RunException(String.format("当前单据已被其他人删除"));
        }
        return true;
    }

    /**
     * 删除校验数据
     *
     * @param id
     * @return
     */
    private boolean deleteVerify(Long id) {
        //判断单据是否已补其他人删除
        SaleChatTraffic chatTraffic = this.getById(id);
        if (chatTraffic == null) {
            throw new RunException(String.format("当前单据已被其他人删除"));
        }
        return true;
    }
}
