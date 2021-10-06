package com.ose.module.sys.model.vo;

import java.util.List;

public class SystemUserVO {
    /**
     * 主键id 用户id
     */
    private String userId;

    /**
     * 用户名 用户名
     */
    private String username;

    /**
     * 头像 头像
     */
    private String realName;

    /**
     * 性别 性别 1:男  0:女  2:保密
     */
    private String avatar;

    private String desc;

    private String password;

    private String token;

    private List<PermissionsVO> permissions;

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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public List<PermissionsVO> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<PermissionsVO> permissions) {
        this.permissions = permissions;
    }
}