package com.example.mytieba.home.recommend.all.model;

import com.example.mytieba.data.DataRepository;
import com.example.mytieba.data.Forum;
import com.example.mytieba.data.Post;
import com.example.mytieba.data.User;
import com.example.mytieba.home.recommend.all.contract.IAllContract;

import java.util.List;

public class IAllModel implements IAllContract.Model {

    private final DataRepository repository = new DataRepository();

    @Override
    public void loadHomePosts(IAllContract.OnLoadPostsCallback callback) {
        try {
            List<Post> posts = repository.getHomePostList();
            if (callback != null) {
                callback.onSuccess(posts);
            }
        } catch (Exception e) {
            if (callback != null) {
                callback.onFailure("加载推荐数据失败: " + e.getMessage());
            }
        }
    }

    @Override
    public Forum getForumById(String forumId) {
        return repository.getForumById(forumId);
    }

    @Override
    public User getUserById(String userId) {
        return repository.getUserById(userId);
    }
}