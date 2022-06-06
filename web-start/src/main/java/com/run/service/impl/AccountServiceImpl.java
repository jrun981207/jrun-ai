package com.run.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.run.Bo.LonginBo;
import com.run.Vo.LonginVo;
import com.run.module.sys.entity.VO.MenuMetaVo;
import com.run.exception.RunException;
import com.run.module.enums.common.WhetherEnum;
import com.run.module.sys.entity.SysMenu;
import com.run.module.sys.entity.SysUser;
import com.run.module.enums.sys.MenuTypeEnum;
import com.run.module.sys.entity.VO.AuthVo;
import com.run.module.sys.entity.VO.MenuListVo;
import com.run.module.sys.service.ISysMenuService;
import com.run.module.sys.service.ISysRoleMenuService;
import com.run.module.sys.service.ISysUserService;
import com.run.service.IAccountService;
import com.run.utils.EnumValue;
import com.run.utils.JsonUtils;
import com.run.utils.ScanningFileUtil;
import lombok.SneakyThrows;
import mybatis.mate.annotation.Algorithm;
import mybatis.mate.config.EncryptorProperties;
import mybatis.mate.encrypt.IEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
@Primary
public class AccountServiceImpl implements IAccountService {
    @Resource
    private IEncryptor encryptor;
    @Resource
    private EncryptorProperties encryptorProperties;
    @Autowired
    private ISysUserService sysUserService;
    @Autowired
    private ISysMenuService sysMenuService;
    @Autowired
    private ISysRoleMenuService roleMenuService;

    @SneakyThrows
    @Override
    public LonginVo login(LonginBo longinBo) {
        String username = longinBo.getUsername();
        String password = longinBo.getPassword();
        if(StringUtils.isBlank(username)){
           throw new RunException("用户名不能为空");
        }
        if(StringUtils.isBlank(password)){
            throw new RunException("密码不能为空");
        }
        LambdaQueryWrapper<SysUser> lambdaQuery = new QueryWrapper<SysUser>().lambda();
        //用户名
        lambdaQuery.and(wrapper ->wrapper.eq(SysUser::getUserCode,username).or().eq(SysUser::getMobile,username));
        //密码，对其密码明文进行加密再查询
        lambdaQuery.eq(SysUser::getPassword,encryptor.encrypt(Algorithm.MD5_32,encryptorProperties.getPassword(), encryptorProperties.getPublicKey(),password,null));
        //查询用户
        SysUser user = sysUserService.getOne(lambdaQuery);
        //判断是否存在
        if(user == null){
            throw new RunException("用户名或密码不正确");
        }
        //注销 防止两人同时登录一账号
        StpUtil.logout(user.getId(),"PC");
        //设置登录信息
        StpUtil.login(user.getId(),"PC");
        //设置当前用户信息到缓存中
        StpUtil.getSession().set("user",user);
        //设置返回信息
        LonginVo rLogin = new LonginVo();
        rLogin.setToken(StpUtil.getTokenValue());
        rLogin.setEnumList(new ScanningFileUtil().packageName());
        System.err.println("参数值"+JsonUtils.objectToJson(rLogin.getEnumList()));
        return rLogin;
    }

    @Override
    public SysUser info() {
        long longinId = Long.parseLong(StpUtil.getLoginId().toString());
        SysUser sysUser = sysUserService.getById(longinId);
        //获取用户菜单权限
        this.getUserMenu(sysUser);
        //更新前面用户缓存信息
        StpUtil.getSession().set("user",sysUser);
        return sysUser;
    }

    /**
     * 获取当前用户菜单
     * @return
     */
    @Override
    public List<MenuListVo> menus() {
        SysUser user = (SysUser) StpUtil.getSession().get("user");
        return user.getMenuList();
    }

    /**
     * 获取当前用户菜单与菜单标记符
     * @param user
     * @return
     */
    private SysUser getUserMenu(SysUser user){
        //判断是否为管理用户
        if(WhetherEnum.YES.getCode().equals(user.getAdmin())){
            //用户菜单
            user.setMenuList(this.getAdminMenuList(null));
            //用户菜单权限
            this.getAdminUserMenuAuth(user);
        } else{
            //用户菜单
            user.setMenuList(this.getUserMenuList(user.getId(),null));
            //用户菜单权限
            this.getUserMenAuth(user);
        }
        return user;
    }

    /**
     * 获取当前用户菜单数据(管理员用户)
     * @param id
     * @return
     */
    private List<MenuListVo> getAdminMenuList(Long id) {
        List<MenuListVo> sysMenuListVoList = null;
        LambdaQueryWrapper<SysMenu> queryWrapper = new QueryWrapper<SysMenu>().lambda();
        if (StrUtil.isEmptyIfStr(id)) {
            queryWrapper.eq(SysMenu::getParentId,0);
        } else {
            queryWrapper.eq(SysMenu::getParentId, id);
        }
        queryWrapper.ne(SysMenu::getType, MenuTypeEnum.BUTTON.getCode());

        queryWrapper.orderByAsc(SysMenu::getSort);
        List<SysMenu> sysMenuList = sysMenuService.list(queryWrapper);
        if (CollectionUtils.isNotEmpty(sysMenuList)) {
            sysMenuListVoList = new ArrayList<>();
            for (SysMenu sysMenu : sysMenuList) {
                MenuListVo sysMenuVo = new MenuListVo();
                //复制数据
                BeanUtil.copyProperties(sysMenu, sysMenuVo);
                MenuMetaVo sysMenuMetaVo = new MenuMetaVo();
                BeanUtil.copyProperties(sysMenu, sysMenuMetaVo);
                sysMenuVo.setMeta(sysMenuMetaVo);
                //查询下级菜单
                sysMenuVo.setChildren(getAdminMenuList(sysMenu.getId()));
                sysMenuListVoList.add(sysMenuVo);
            }
        }
        return sysMenuListVoList;
    }

    /**
     * 查询当前用户数据（非管理员用户）
     * @param userId
     * @param parentId
     * @return
     */
    private List<MenuListVo> getUserMenuList(Long userId,Long parentId) {
        List<MenuListVo> sysMenuListVoList = null;
        List<SysMenu> sysMenuList = roleMenuService.getUserRoleMenu(userId, parentId);
        if (CollectionUtils.isNotEmpty(sysMenuList)) {
            sysMenuListVoList = new ArrayList<>();
            for (SysMenu sysMenu : sysMenuList) {
                MenuListVo sysMenuVo = new MenuListVo();
                //复制数据
                BeanUtil.copyProperties(sysMenu, sysMenuVo);
                MenuMetaVo sysMenuMetaVo = new MenuMetaVo();
                BeanUtil.copyProperties(sysMenu, sysMenuMetaVo);
                sysMenuVo.setMeta(sysMenuMetaVo);
                //查询下级菜单
                sysMenuVo.setChildren(getUserMenuList(userId,sysMenu.getId()));
                sysMenuListVoList.add(sysMenuVo);
            }
        }
        return sysMenuListVoList;
    }

    /**
     * 获取用户菜单权限（管理员）
     * @param user
     */
    private void getAdminUserMenuAuth(SysUser user){
        LambdaQueryWrapper<SysMenu> lambda = new QueryWrapper<SysMenu>().lambda();
        lambda.isNotNull(SysMenu::getAuth);
        List<SysMenu> adminUserMenuList = sysMenuService.list(lambda);
        if(CollectionUtils.isNotEmpty(adminUserMenuList)){
            List<AuthVo> menusAuthList = new ArrayList<>();
            adminUserMenuList.forEach(menu ->{
                String authValue = menu.getAuth();
                String[] authArray = authValue.split(",");
                for (String auth : authArray) {
                    AuthVo authVo = new AuthVo();
                    authVo.setValue(auth);
                    authVo.setLabel(menu.getTitle());
                    menusAuthList.add(authVo);
                }
            });
            user.setPermissions(menusAuthList);
        }
    }

    /**
     * 获取用户菜单权限（非管理员）
     * @param user
     */
    private void getUserMenAuth(SysUser user){
        List<AuthVo> userRoleMenuAuthList = roleMenuService.getUserRoleMenuAuth(user.getId());
        if(CollectionUtils.isNotEmpty(userRoleMenuAuthList)){
            List<AuthVo> menusAuthList = new ArrayList<>();
            userRoleMenuAuthList.forEach(menusAuth ->{
                String authValue = menusAuth.getValue();
                String[] authArray = authValue.split(",");
                for (String auth : authArray) {
                    AuthVo authVo = new AuthVo();
                    authVo.setValue(auth);
                    authVo.setLabel(menusAuth.getLabel());
                    menusAuthList.add(authVo);
                }
            });
            user.setPermissions(menusAuthList);
        }
    }
}
