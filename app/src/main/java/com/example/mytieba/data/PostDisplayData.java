package com.example.mytieba.data;

import java.io.Serializable;

public class PostDisplayData implements Serializable {
    private Post post;
    private Forum forum;
    private User user;


    public PostDisplayData() {
    }

    public PostDisplayData(Post post, Forum forum, User user) {
        this.post = post;
        this.forum = forum;
        this.user = user;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }

    public Forum getForum() {
        return forum;
    }

    public void setForum(Forum forum) {
        this.forum = forum;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
