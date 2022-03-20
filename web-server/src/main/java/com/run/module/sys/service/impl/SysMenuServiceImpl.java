package com.run.module.sys.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.run.module.sys.entity.SysMenu;
import com.run.module.sys.entity.VO.SysMenuTreeVo;
import com.run.module.sys.mapper.SysMenuMapper;
import com.run.module.sys.service.ISysMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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
     * @return
     */
    @Override
    public List<SysMenuTreeVo> allTreeList() {
        return getMenuTreeList(null);
    }

    /************************************************** 私有方法 *********************************************/
    private List<SysMenuTreeVo> getMenuTreeList(Long id) {
        List<SysMenuTreeVo> sysMenuVoList = null;
        LambdaQueryWrapper<SysMenu> queryWrapper = new QueryWrapper<SysMenu>().lambda();
        if (StrUtil.isEmptyIfStr(id)) {
            queryWrapper.isNull(SysMenu::getParentId);
        } else {
            queryWrapper.eq(SysMenu::getParentId, id);
        }
        queryWrapper.orderByAsc(SysMenu::getSort);
        List<SysMenu> sysMenuList = this.list(queryWrapper);
        if (CollectionUtils.isNotEmpty(sysMenuList)) {
            sysMenuVoList = new ArrayList<>();
            for (SysMenu sysMenu : sysMenuList) {
                SysMenuTreeVo sysMenuVo = new SysMenuTreeVo();
                //复制数据
                BeanUtil.copyProperties(sysMenu, sysMenuVo);
                //查询下级菜单
                sysMenuVo.setChildren(getMenuTreeList(sysMenu.getId()));
                sysMenuVoList.add(sysMenuVo);
            }
        }
        return sysMenuVoList;
    }
}
