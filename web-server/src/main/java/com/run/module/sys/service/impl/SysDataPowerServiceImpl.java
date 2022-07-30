package com.run.module.sys.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.run.exception.RunException;
import com.run.module.sys.entity.SysDataPower;
import com.run.module.sys.entity.SysDataPowerLine;
import com.run.module.sys.entity.VO.SysDataPowerTreeVo;
import com.run.module.sys.mapper.SysDataPowerMapper;
import com.run.module.sys.service.ISysDataPowerLineService;
import com.run.module.sys.service.ISysDataPowerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.run.utils.OPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 数据权限表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-06-09
 */
@Service
@Primary
public class SysDataPowerServiceImpl extends ServiceImpl<SysDataPowerMapper, SysDataPower> implements ISysDataPowerService {
    @Autowired
    private ISysDataPowerLineService dataPowerLineService;

    /**
     * 列表查询
     *
     * @param map
     * @return
     */
    @Override
    public IPage<SysDataPower> page(HashMap<String, Object> map) {
        LambdaQueryWrapper<SysDataPower> lambda = new QueryWrapper<SysDataPower>().lambda();
        IPage<SysDataPower> page = this.page(new OPage<SysDataPower>().getPage(map), lambda);
        return page;
    }

    /**
     * 查询所有数据
     *
     * @return
     */
    @Override
    public List<SysDataPowerTreeVo> allTreeList() {
        List<SysDataPowerTreeVo> dataPowerTree = null;
        List<SysDataPower> dataPowerList = this.list();
        if (CollectionUtils.isNotEmpty(dataPowerList)) {
            dataPowerTree = new ArrayList<>();
            for (SysDataPower dataPower : dataPowerList) {
                SysDataPowerTreeVo dataPowerTreeVo = new SysDataPowerTreeVo();
                dataPowerTreeVo.setKey(dataPower.getId());
                dataPowerTreeVo.setLabel(dataPower.getRule());
                dataPowerTree.add(dataPowerTreeVo);
            }
        }
        return dataPowerTree;
    }

    /**
     * 添加数据权限
     *
     * @param dataPower
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysDataPower create(SysDataPower dataPower) {
        //数据校验
        createVerify(dataPower);
        //保存主表
        this.save(dataPower);
        //保存明细
        List<SysDataPowerLine> dataPowerLineList = dataPower.getDataPowerLineList();
        for (SysDataPowerLine dataPowerLine : dataPowerLineList) {
            dataPowerLine.setDataPowerId(dataPower.getId());
            dataPowerLineService.save(dataPowerLine);
        }
        return dataPower;
    }

    /**
     * 查询数据权限
     *
     * @param id
     * @return
     */
    @Override
    public SysDataPower info(Long id) {
        SysDataPower dataPower = this.getById(id);
        if (dataPower == null) {
            throw new RunException(String.format("当前订单已被删除"));
        }
        dataPower.setDataPowerLineList(dataPowerLineService.lambdaSaleOrderLine(id));
        return dataPower;
    }

    /**
     * 更新数据权限
     *
     * @param dataPower
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysDataPower update(SysDataPower dataPower) {
        //数据校验
        updateVerify(dataPower);
        //更新数据
        this.updateById(dataPower);
        //更新明细数据
        dataPowerLineService.updateDataPowerList(dataPower);
        return dataPower;
    }

    /**
     * 删除数据权限
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public boolean delete(Long id) {
        SysDataPower dataPower = this.getById(id);
        //数据校验
        deleteVerify(dataPower);
        //删除数据
        this.removeById(id);
        return true;
    }


    /**
     * 查询所有表名
     *
     * @return
     */
    @Override
    public List<HashMap<String, Object>> sysTableAll() {
        return this.getBaseMapper().sysTableAll();
    }

    /**
     * 查询表的所有字段
     *
     * @param param
     * @return
     */
    @Override
    public IPage<HashMap<String, Object>> sysTableColumn(Map<String, Object> param) {
        Page<HashMap<String, Object>> page = new OPage<HashMap<String, Object>>().getPage(param);
        page.setRecords(this.getBaseMapper().sysTableColumn(page, param));
        return page;
    }

    /****************************************************************************************私有方法************************************************************************************************/

    /**
     * 添加核验
     *
     * @param dataPower
     * @return
     */
    private boolean createVerify(SysDataPower dataPower) {
        //规则
        if (StrUtil.isEmptyIfStr(dataPower.getRule())) {
            throw new RunException(String.format("规则不能为空"));
        }
        //表名
        if (StrUtil.isEmptyIfStr(dataPower.getTableName())) {
            throw new RunException(String.format("表名不能为空"));
        }
        //明细数据
        List<SysDataPowerLine> dataPowerLineList = dataPower.getDataPowerLineList();
        if (CollectionUtils.isNotEmpty(dataPowerLineList)) {
            for (SysDataPowerLine dataPowerLine : dataPowerLineList) {
                //判断逻辑是否为空
                if (StrUtil.isEmptyIfStr(dataPowerLine.getLogic())) {
                    throw new RunException(String.format("逻辑不能为空"));
                }
                //字段不能为空
                if (StrUtil.isEmptyIfStr(dataPowerLine.getColumnName())) {
                    throw new RunException(String.format("字段不能为空"));
                }
                //条件不能为空
                if (StrUtil.isEmptyIfStr(dataPowerLine.getCost())) {
                    throw new RunException(String.format("条件不能为空"));
                }
                //值不能为空
                if (StrUtil.isEmptyIfStr(dataPowerLine.getValue())) {
                    throw new RunException(String.format("值不能为空"));
                }
            }
        } else {
            throw new RunException(String.format("明细不能为空"));
        }
        return true;
    }

    /**
     * 数据校验
     *
     * @param dataPower
     * @return
     */
    private boolean updateVerify(SysDataPower dataPower) {
        SysDataPower sysDataPower = this.getById(dataPower.getId());
        if (sysDataPower == null) {
            throw new RunException(String.format("当前数据权限已被删除"));
        }

        //规则
        if (StrUtil.isEmptyIfStr(dataPower.getRule())) {
            throw new RunException(String.format("规则不能为空"));
        }
        //表名
        if (StrUtil.isEmptyIfStr(dataPower.getTableName())) {
            throw new RunException(String.format("表名不能为空"));
        }
        //明细数据
        List<SysDataPowerLine> dataPowerLineList = dataPower.getDataPowerLineList();
        if (CollectionUtils.isNotEmpty(dataPowerLineList)) {
            for (SysDataPowerLine dataPowerLine : dataPowerLineList) {
                //判断逻辑是否为空
                if (StrUtil.isEmptyIfStr(dataPowerLine.getLogic())) {
                    throw new RunException(String.format("逻辑不能为空"));
                }
                //字段不能为空
                if (StrUtil.isEmptyIfStr(dataPowerLine.getColumnName())) {
                    throw new RunException(String.format("字段不能为空"));
                }
                //条件不能为空
                if (StrUtil.isEmptyIfStr(dataPowerLine.getCost())) {
                    throw new RunException(String.format("条件不能为空"));
                }
                //值不能为空
                if (StrUtil.isEmptyIfStr(dataPowerLine.getValue())) {
                    throw new RunException(String.format("值不能为空"));
                }
            }
        } else {
            throw new RunException(String.format("明细不能为空"));
        }
        return true;
    }

    /**
     * 删除数据权限校验
     *
     * @param dataPower
     * @return
     */
    private boolean deleteVerify(SysDataPower dataPower) {
        //判断数据权限是否已被删除
        if (dataPower == null) {
            throw new RunException(String.format("当前数据权限已被删除"));
        }
        return true;
    }

}
