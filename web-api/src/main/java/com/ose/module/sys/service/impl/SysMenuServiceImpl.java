package com.ose.module.sys.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.ose.module.sys.bo.SysMenuBo;
import com.ose.module.sys.entity.SysMenu;
import com.ose.module.sys.enums.SysMenuTypeEnum;
import com.ose.module.sys.mapper.SysMenuMapper;
import com.ose.module.sys.service.SysMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ose.module.sys.vo.SysMenuListVo;
import com.ose.module.sys.vo.SysMenuMetaVo;
import com.ose.module.sys.vo.SysMenuTreeVo;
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
 * @since 2022-02-28
 */
@Service
@Primary
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements SysMenuService {

    /**
     * 获取菜单tree列表
     *
     * @param param
     * @return
     */
    @Override
    public List<SysMenuTreeVo> menuTreeList(HashMap<String, Object> param) {
        Boolean onButton = false;
        if (!StrUtil.isEmptyIfStr(param.get("onButton"))) {
            onButton = true;
        }
        return this.getMenuTreeList(null, onButton);
    }

    @Override
    public List<SysMenuListVo> menu(HashMap<String, Object> param) {
        return this.getMenuList(null);
    }

    @Override
    public SysMenu saveMenu(SysMenuBo sysMenuBo) {
        // 保存验证数据
        saveVerify(sysMenuBo);
        SysMenu sysMenu = new SysMenu();
        //复制对象
        BeanUtil.copyProperties(sysMenuBo, sysMenu);
        //保存数据
        this.save(sysMenu);
        return sysMenu;
    }

    @Override
    public SysMenu updateMenu(SysMenuBo sysMenuBo) {
        //修改验证数据
        updateVerify(sysMenuBo);
        SysMenu sysMenu = new SysMenu();
        BeanUtil.copyProperties(sysMenuBo, sysMenu);
        this.updateById(sysMenu);
        return sysMenu;
    }


    /************************************************** 私有方法 *********************************************/
    private List<SysMenuTreeVo> getMenuTreeList(String id, Boolean onButton) {
        List<SysMenuTreeVo> sysMenuVoList = null;
        LambdaQueryWrapper<SysMenu> queryWrapper = new QueryWrapper<SysMenu>().lambda();
        if (StrUtil.isEmptyIfStr(id)) {
            queryWrapper.isNull(SysMenu::getParentId);
        } else {
            queryWrapper.eq(SysMenu::getParentId, id);
        }
        if (onButton) {
            queryWrapper.ne(SysMenu::getType, SysMenuTypeEnum.BUTTON.getCode());
        }
        queryWrapper.orderByAsc(SysMenu::getSort);
        List<SysMenu> sysMenuList = this.list(queryWrapper);
        if (CollectionUtils.isNotEmpty(sysMenuList)) {
            sysMenuVoList = new ArrayList<>();
            for (SysMenu sysMenu : sysMenuList) {
                SysMenuTreeVo sysMenuVo = new SysMenuTreeVo();
                //复制数据
                BeanUtil.copyProperties(sysMenu, sysMenuVo);
                sysMenuVo.setKey(sysMenu.getId());//Key
                sysMenuVo.setLabel(sysMenu.getTitle());//标题
                //查询下级菜单
                sysMenuVo.setChildren(getMenuTreeList(sysMenu.getId(), onButton));
                sysMenuVoList.add(sysMenuVo);
            }
        }
        return sysMenuVoList;
    }

    private List<SysMenuListVo> getMenuList(String id) {
        List<SysMenuListVo> sysMenuListVoList = null;
        LambdaQueryWrapper<SysMenu> queryWrapper = new QueryWrapper<SysMenu>().lambda();
        if (StrUtil.isEmptyIfStr(id)) {
            queryWrapper.isNull(SysMenu::getParentId);
        } else {
            queryWrapper.eq(SysMenu::getParentId, id);
        }
        queryWrapper.ne(SysMenu::getType, SysMenuTypeEnum.BUTTON.getCode());

        queryWrapper.orderByAsc(SysMenu::getSort);
        List<SysMenu> sysMenuList = this.list(queryWrapper);
        if (CollectionUtils.isNotEmpty(sysMenuList)) {
            sysMenuListVoList = new ArrayList<>();
            for (SysMenu sysMenu : sysMenuList) {
                SysMenuListVo sysMenuVo = new SysMenuListVo();
                //复制数据
                BeanUtil.copyProperties(sysMenu, sysMenuVo);
                SysMenuMetaVo sysMenuMetaVo = new SysMenuMetaVo();
                sysMenuMetaVo.setIcon(sysMenu.getIcon());
                sysMenuMetaVo.setTitle(sysMenu.getTitle());
                sysMenuMetaVo.setSort(sysMenu.getSort());
                sysMenuVo.setMeta(sysMenuMetaVo);
                //查询下级菜单
                sysMenuVo.setChildren(getMenuList(sysMenu.getId()));
                sysMenuListVoList.add(sysMenuVo);
            }
        }
        return sysMenuListVoList;
    }

    private boolean saveVerify(SysMenuBo sysMenuBo) {

        return true;
    }

    private boolean updateVerify(SysMenuBo sysMenuBo) {

        return true;
    }
}
