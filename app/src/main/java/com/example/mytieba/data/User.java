package com.example.mytieba.data;

import java.io.Serializable;

public class User implements Serializable {
    private String id;      // 用户 ID
    private Object avatar;   // 用户头像
    private String name;  // 用户昵称
    private String ip;       // 用户 IP

    public User() {
    }

    public User(String id, Object avatar, String name, String ip) {
        this.id = id;
        this.avatar = avatar;
        this.name = name;
        this.ip = ip;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Object getAvatar() {
        return avatar;
    }

    public void setAvatar(Object avatar) {
        this.avatar = avatar;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }
}
