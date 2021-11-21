package com.ose.module.sys.model.vo;

import java.util.List;

public class UserInfoVO {

    //用户ID
    private  String userId;
    //用户名
    private String username;
    //密码
    private String password;
    //角色名称
    private  String realName;

    private String avatar;

    private String desc;
    //Token
    private String token;
    //菜单集合
    private List<PermissionsVO> permissionsList;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public List<PermissionsVO> getPermissionsList() {
        return permissionsList;
    }

    public void setPermissionsList(List<PermissionsVO> permissionsList) {
        this.permissionsList = permissionsList;
    }
}