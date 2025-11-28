package com.example.mytieba.data;

import androidx.annotation.NonNull;

import java.io.Serializable;
import java.util.List;

public class Post implements Serializable {
    private String id;              // 帖子 ID
    private String forumId;             // 所属吧 ID
    private String authorId;             // 作者 ID
    private String contentTitle;     // 帖子标题
    private String contentBody;      // 帖子正文
    private List<Object> imageResIds; // 图片资源列表
    private long postTime; // 发布时间（时间戳，毫秒）
    private long retweetCount;        // 转发数
    private long commentCount;        // 评论数
    private long endorseCount;        // 点赞数
    private boolean isEndorse;       // 是否点赞
    private String ip;               // 发帖 IP

    public Post() {
    }
    
    public Post(String id, String forumId, String authorId, String contentTitle, String contentBody,
                List<Object> imageResIds, long postTime, long retweetCount, long commentCount,
                long endorseCount, boolean isEndorse, String ip) {
        this.id = id;
        this.forumId = forumId;
        this.authorId = authorId;
        this.contentTitle = contentTitle;
        this.contentBody = contentBody;
        this.imageResIds = imageResIds;
        this.postTime = postTime;
        this.retweetCount = retweetCount;
        this.commentCount = commentCount;
        this.endorseCount = endorseCount;
        this.isEndorse = isEndorse;
        this.ip = ip;
    }

    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getForumId() {
        return forumId;
    }

    public void setForumId(String forumId) {
        this.forumId = forumId;
    }

    public String getAuthorId() {
        return authorId;
    }

    public void setAuthorId(String authorId) {
        this.authorId = authorId;
    }

    public String getContentTitle() {
        return contentTitle;
    }

    public void setContentTitle(String contentTitle) {
        this.contentTitle = contentTitle;
    }

    public String getContentBody() {
        return contentBody;
    }

    public void setContentBody(String contentBody) {
        this.contentBody = contentBody;
    }

    public List<Object> getImageResIds() {
        return imageResIds;
    }

    public void setImageResIds(List<Object> imageResIds) {
        this.imageResIds = imageResIds;
    }

    public long getPostTime() {
        return postTime;
    }

    public void setPostTime(long postTime) {
        this.postTime = postTime;
    }

    public long getRetweetCount() {
        return retweetCount;
    }

    public void setRetweetCount(long retweetCount) {
        this.retweetCount = retweetCount;
    }

    public long getCommentCount() {
        return commentCount;
    }

    public void setCommentCount(long commentCount) {
        this.commentCount = commentCount;
    }

    public long getEndorseCount() {
        return endorseCount;
    }

    public void setEndorseCount(long endorseCount) {
        this.endorseCount = endorseCount;
    }

    public boolean isEndorse() {
        return isEndorse;
    }

    public void setEndorse(boolean endorse) {
        isEndorse = endorse;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    @NonNull
    @Override
    public String toString() {
        return "Post{" +
                "id='" + id + '\'' +
                ", forumId='" + forumId + '\'' +
                ", authorId='" + authorId + '\'' +
                ", contentTitle='" + contentTitle + '\'' +
                ", contentBody='" + contentBody + '\'' +
                ", imageResIds=" + imageResIds +
                ", postTime=" + postTime +
                ", retweetCount=" + retweetCount +
                ", commentCount=" + commentCount +
                ", endorseCount=" + endorseCount +
                ", isEndorse=" + isEndorse +
                ", ip='" + ip + '\'' +
                '}';
    }

    

}
