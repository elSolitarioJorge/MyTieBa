package com.example.mytieba.data;

import java.io.Serializable;

public class Forum implements Serializable {
    private String id;            // 吧 ID
    private Object avatar;        // 吧头像
    private String name;       // 吧名
    private long memberCount;   // 成员人数
    private long postCount;     // 帖子数
    private long heat;          // 热度

    public Forum() {
    }

    public Forum(String id, Object avatar, String name, long memberCount, long postCount, long heat) {
        this.id = id;
        this.avatar = avatar;
        this.name = name;
        this.memberCount = memberCount;
        this.postCount = postCount;
        this.heat = heat;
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

    public long getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(long memberCount) {
        this.memberCount = memberCount;
    }

    public long getPostCount() {
        return postCount;
    }

    public void setPostCount(long postCount) {
        this.postCount = postCount;
    }

    public long getHeat() {
        return heat;
    }

    public void setHeat(long heat) {
        this.heat = heat;
    }
}
