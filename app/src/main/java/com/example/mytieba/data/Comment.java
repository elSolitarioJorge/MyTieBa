package com.example.mytieba.data;

import java.io.Serializable;
import java.util.List;

public class Comment implements Serializable {
    private String id;   // 评论 ID
    private String authorId;     // 作者 ID
    private String content;  // 评论内容
    private List<Object> imageResIds; // 图片资源列表
    private long createTime; // 发布时间（时间戳，毫秒）
    private String ip;       // IP地址
    private long endorseCount;  // 点赞数
    private int floor;  // 楼层


    public Comment() {
    }

    public Comment(String id, String authorId, String content, List<Object> imageResIds, long createTime, String ip, long endorseCount, int floor) {
        this.id = id;
        this.authorId = authorId;
        this.content = content;
        this.imageResIds = imageResIds;
        this.createTime = createTime;
        this.ip = ip;
        this.endorseCount = endorseCount;
        this.floor = floor;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAuthorId() {
        return authorId;
    }

    public void setAuthorId(String authorId) {
        this.authorId = authorId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<Object> getImageResIds() {
        return imageResIds;
    }

    public void setImageResIds(List<Object> imageResIds) {
        this.imageResIds = imageResIds;
    }

    public long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public long getEndorseCount() {
        return endorseCount;
    }

    public void setEndorseCount(int endorseCount) {
        this.endorseCount = endorseCount;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "id='" + id + '\'' +
                ", authorId='" + authorId + '\'' +
                ", content='" + content + '\'' +
                ", imageResIds=" + imageResIds +
                ", createTime=" + createTime +
                ", ip='" + ip + '\'' +
                ", endorseCount=" + endorseCount +
                ", floor=" + floor +
                '}';
    }
}
