package com.ose.module.sys.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.ose.config.CustomIdGenerator;
import com.ose.exception.OSEException;
import com.ose.module.sys.entity.SysMenu;
import com.ose.module.sys.enums.SysMenuTypeEnum;
import com.ose.module.sys.mapper.SysMenuMapper;
import com.ose.module.sys.service.SysMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ose.module.sys.vo.SysMenuVo;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 系统菜单表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-02-23
 */
@Service
@Primary
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements SysMenuService {

    /**
     * 获取所有菜单数据
     * @param param
     * @return
     */
    @Override
    public List<SysMenuVo> menuList(HashMap<String, Object> param) {
        return getMenuList(null);
    }

    /**
     * 菜单保存
     * @param menu
     * @return
     */
    @Override
    public SysMenu menuSave(SysMenu menu) {
        //保存数据验证
        saveVerify(menu);
        this.save(menu);
        return menu;
    }

    /**
     * 菜单修改
     * @param menu
     * @return
     */
    @Override
    public SysMenu menuUpdate(SysMenu menu) {
        // 修改数据验证
        updateVerify(menu);
        this.updateById(menu);
        return null;
    }


    /************************************************** 私有方法 *********************************************/
    private List<SysMenuVo> getMenuList(String id){
        List<SysMenuVo> sysMenuVoList = null;
        LambdaQueryWrapper<SysMenu> queryWrapper = new QueryWrapper<SysMenu>().lambda();
        if(StrUtil.isEmptyIfStr(id)){
            queryWrapper.isNull(SysMenu::getParentId);
        }else {
            queryWrapper.eq(SysMenu::getParentId,id);
        }
        //排除按钮数据
        queryWrapper.ne(SysMenu::getType, SysMenuTypeEnum.MENU_BUTTON.getCode());
        List<SysMenu> sysMenuList = this.list(queryWrapper);
        if(CollectionUtils.isNotEmpty(sysMenuList)){
            sysMenuVoList = new ArrayList<>();
            for (SysMenu sysMenu : sysMenuList) {
                SysMenuVo sysMenuVo = new SysMenuVo();
                sysMenuVo.setId(sysMenu.getId());//ID
                sysMenuVo.setKey(sysMenu.getSubtitle());//名称
                sysMenuVo.setLabel(sysMenu.getLabel());//名称
                sysMenuVo.setType(sysMenu.getType());//类型
                sysMenuVo.setSubtitle(sysMenu.getSubtitle());//副标题
                sysMenuVo.setPath(sysMenu.getPath());//路径
                sysMenuVo.setAuto(sysMenu.getAuto());//权限码
                sysMenuVo.setOpentype(sysMenu.getOpentype());//打开方式
                sysMenuVo.setAuth(sysMenu.getSubtitle());//ID
                //查询下级菜单
                sysMenuVo.setChildren(getMenuList(sysMenu.getId()));
                sysMenuVoList.add(sysMenuVo);
            }
        }
        return sysMenuVoList;
    }

    /**
     * 菜单保存验证
     * @param sysMenu
     * @return
     */
    private boolean saveVerify(SysMenu sysMenu) {

        if(StrUtil.isEmpty(sysMenu.getLabel())){
            throw new OSEException("请输入标题");
        }
        //不为菜单按钮时,需控制路径不能为空
        if(!sysMenu.getType().equals(SysMenuTypeEnum.MENU_BUTTON.getCode()) && StrUtil.isEmpty(sysMenu.getPath())){
            throw new OSEException("请输入路径");
        }
        //为菜单按钮时,需控制
        if(!sysMenu.getType().equals(SysMenuTypeEnum.MENU_BUTTON.getCode()) && StrUtil.isEmpty(sysMenu.getPath())){
            throw new OSEException("请输入路径");
        }
        LambdaQueryWrapper<SysMenu> queryWrapper = new QueryWrapper<SysMenu>().lambda();
        queryWrapper.eq(SysMenu::getLabel,sysMenu.getLabel());
        List<SysMenu> menuList = this.list(queryWrapper);
        if(CollectionUtils.isNotEmpty(menuList)){
            throw new OSEException(String.format("标题[%s],已经存在，请重复输入",sysMenu.getLabel()));
        }
        return true;
    }

    /**
     * 菜单更新验证
     * @param sysMenu
     * @return
     */
    private boolean updateVerify(SysMenu sysMenu) {

        if(StrUtil.isEmpty(sysMenu.getLabel())){
            throw new OSEException("请输入标题");
        }
        //不为菜单按钮时,需控制路径不能为空
        if(!sysMenu.getType().equals(SysMenuTypeEnum.MENU_BUTTON.getCode()) && StrUtil.isEmpty(sysMenu.getPath())){
            throw new OSEException("请输入路径");
        }
        //为菜单按钮时,需控制
        if(!sysMenu.getType().equals(SysMenuTypeEnum.MENU_BUTTON.getCode()) && StrUtil.isEmpty(sysMenu.getPath())){
            throw new OSEException("请输入路径");
        }
        LambdaQueryWrapper<SysMenu> queryWrapper = new QueryWrapper<SysMenu>().lambda();
        queryWrapper.eq(SysMenu::getLabel,sysMenu.getLabel());
        queryWrapper.ne(SysMenu::getId,sysMenu.getId());
        List<SysMenu> menuList = this.list(queryWrapper);
        if(CollectionUtils.isNotEmpty(menuList)){
            throw new OSEException(String.format("标题[%s],已经存在，请重复输入",sysMenu.getLabel()));
        }
        return true;
    }
}
