package com.run.module.sys.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.run.Vo.SelectVo;
import com.run.module.sys.entity.BO.UserBO;
import com.run.module.sys.entity.SysUser;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 用户表  服务类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-10
 */
public interface ISysUserService extends IService<SysUser> {

    /**
     * 查询用户分页信息
     * @param map
     * @return
     */
    IPage page(Map<String,Object> map);

    /**
     * 用户下拉选择数据查询
     * @param map
     * @return
     */
    List<SelectVo> selectAll(Map<String,Object> map);

    /**
     * 添加用户
     * @param userBO
     * @return
     */
    SysUser create(UserBO userBO);


    /**
     * 获取用户信息
     * @param id
     * @return
     */
    SysUser get(Long id);

    /**
     * 修改用户
     * @param userBO
     * @return
     */
    SysUser modify(UserBO userBO);

    /**
     * 删除用户
     * @param id
     * @return
     */
    boolean delete(Long id);

}
