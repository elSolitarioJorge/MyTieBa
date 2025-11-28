package com.example.mytieba.data;

import java.util.List;

public interface DataSource {

    List<Post> getHomePostList();


    List<Post> getPostsByForum(String forumId);


    Post getPostById(String postId);


    List<Comment> getCommentsByPost(String postId);


    Forum getForumById(String forumId);


    User getUserById(String userId);


    List<Forum> getForumList();
}
