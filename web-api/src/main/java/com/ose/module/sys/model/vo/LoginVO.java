package com.ose.module.sys.model.vo;

public class LoginVO {

    //用户ID
    private  String id;
    //用户名
    private String username;
    //token
    private String token;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }



}