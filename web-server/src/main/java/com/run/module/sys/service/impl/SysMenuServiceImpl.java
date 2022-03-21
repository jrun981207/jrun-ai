package com.run.module.sys.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.run.exception.RunException;
import com.run.module.enums.sys.MenuTypeEnum;
import com.run.module.sys.entity.SysMenu;
import com.run.module.sys.entity.VO.SysMenuTreeVo;
import com.run.module.sys.mapper.SysMenuMapper;
import com.run.module.sys.service.ISysMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 系统菜单表 服务实现类
 * </p>
 *
 * @author Jrun
 * @since 2022-03-13
 */
@Service
@Primary
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements ISysMenuService {

    /**
     * 查询所有数据
     *
     * @return
     */
    @Override
    public List<SysMenuTreeVo> allTreeList(Map<String, Object> map) {
        Boolean noButton = false;
        if (!StrUtil.isEmptyIfStr(map.get("noType"))) {
            noButton = true;
        }
        return getMenuTreeList(null, noButton);
    }

    /**
     * 菜单菜单
     *
     * @param sysMenu
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysMenu create(SysMenu sysMenu) {
        createVerify(sysMenu);
        this.save(sysMenu);
        return sysMenu;
    }

    /**
     * 更新菜单
     *
     * @param sysMenu
     * @return
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public SysMenu modify(SysMenu sysMenu) {
        updateVerify(sysMenu);
        this.updateById(sysMenu);
        return sysMenu;
    }

    /**
     * 删除菜单
     *
     * @param id
     */
    @Override
    @Transactional(rollbackFor = RunException.class)
    public void delete(Long id) {
        deleteVerify(id);
        this.removeById(id);
    }

    /************************************************** 私有方法 *********************************************/
    private List<SysMenuTreeVo> getMenuTreeList(Long id, Boolean noButton) {
        List<SysMenuTreeVo> sysMenuVoList = null;
        LambdaQueryWrapper<SysMenu> queryWrapper = new QueryWrapper<SysMenu>().lambda();
        if (StrUtil.isEmptyIfStr(id)) {
            queryWrapper.eq(SysMenu::getParentId, 0L);
        } else {
            queryWrapper.eq(SysMenu::getParentId, id);
        }
        if (noButton) {
            queryWrapper.ne(SysMenu::getType, MenuTypeEnum.BUTTON.getCode());
        }
        queryWrapper.orderByAsc(SysMenu::getSort);
        List<SysMenu> sysMenuList = this.list(queryWrapper);
        if (CollectionUtils.isNotEmpty(sysMenuList)) {
            sysMenuVoList = new ArrayList<>();
            for (SysMenu sysMenu : sysMenuList) {
                SysMenuTreeVo sysMenuVo = new SysMenuTreeVo();
                //复制数据
                BeanUtil.copyProperties(sysMenu, sysMenuVo);
                sysMenuVo.setKey(sysMenu.getId());
                sysMenuVo.setLabel(sysMenu.getTitle());
                //查询下级菜单
                sysMenuVo.setChildren(getMenuTreeList(sysMenu.getId(), noButton));
                sysMenuVoList.add(sysMenuVo);
            }
        }
        return sysMenuVoList;
    }

    /**
     * 新增验证
     *
     * @return
     */
    private boolean createVerify(SysMenu sysMenu) {

        if (sysMenu.getType() == null) {
            throw new RunException("类型不能为空");
        }
        if (StrUtil.isEmptyIfStr(sysMenu.getTitle())) {
            throw new RunException("标题不能为空");
        }
        if (sysMenu.getSort() == null) {
            throw new RunException("排序不能为空");
        }

        /**
         * 类型为目录
         */
        if (sysMenu.getType() == MenuTypeEnum.CATALOGUE.getCode()) {
            if (StrUtil.isEmptyIfStr(sysMenu.getName())) {
                throw new RunException("名称不能为空");
            }

            if (StrUtil.isEmptyIfStr(sysMenu.getPath())) {
                throw new RunException("路径不能为空");
            }

            if (StrUtil.isEmptyIfStr(sysMenu.getComponent())) {
                throw new RunException("组件不能为空");
            }

            if (StrUtil.isEmptyIfStr(sysMenu.getRedirect())) {
                throw new RunException("重定向不能为空");
            }
        }

        /**
         * 类型为菜单
         */
        if (sysMenu.getType() == MenuTypeEnum.MENU.getCode()) {

            if (StrUtil.isEmptyIfStr(sysMenu.getParentId())) {
                throw new RunException("上级不能为空");
            }

            if (StrUtil.isEmptyIfStr(sysMenu.getName())) {
                throw new RunException("名称不能为空");
            }

            if (StrUtil.isEmptyIfStr(sysMenu.getPath())) {
                throw new RunException("路径不能为空");
            }

            if (StrUtil.isEmptyIfStr(sysMenu.getComponent())) {
                throw new RunException("组件不能为空");
            }

        }

        /**
         * 类型不为目录时需  判断所选上级是否已被删除
         */
        if(sysMenu.getType() != MenuTypeEnum.CATALOGUE.getCode()){
            SysMenu menu = this.getById(sysMenu.getParentId());
            if(menu == null){
                throw new RunException(String.format("上级已被删除，请重新选择"));
            }
        }
        return true;
    }

    /**
     * 更新验证
     *
     * @param sysMenu
     * @return
     */
    private boolean updateVerify(SysMenu sysMenu) {
        SysMenu menu = this.getById(sysMenu.getId());
        if(menu == null){
            throw new RunException(String.format("菜单[%s]已被删除，不可修改",sysMenu.getTitle()));
        }
        createVerify(sysMenu);
        return true;
    }

    /**
     * 删除验证
     * @param id
     * @return
     */
    private boolean deleteVerify(Long id) {
        //判断是否已经删除
        SysMenu menu = this.getById(id);
        if(menu == null){
            throw new RunException(String.format("菜单已被删除，不可再次删除"));
        }
        //判断是否存在下级 存在下级需先删除下级
        List<SysMenu> menuList = this.list(new QueryWrapper<SysMenu>().lambda().eq(SysMenu::getParentId, id));
        if(CollectionUtils.isNotEmpty(menuList)){
            throw new RunException(String.format("[%s]存在下级,请先删除下级",menu.getTitle()));
        }
        return true;
    }
}
