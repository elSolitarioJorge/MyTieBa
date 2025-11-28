package com.example.mytieba.forumhome.hot.model;

import com.example.mytieba.data.DataRepository;
import com.example.mytieba.data.Forum;
import com.example.mytieba.data.Post;
import com.example.mytieba.data.User;
import com.example.mytieba.forumhome.hot.contract.IForumHotContract;

import java.util.List;

public class IForumHotModel implements IForumHotContract.Model {
    private final DataRepository repository = new DataRepository();

    @Override
    public void loadPostsByForum(String forumId, IForumHotContract.OnLoadPostsCallback callback) {
        try {
            List<Post> posts = repository.getPostsByForum(forumId);
            if (callback != null) {
                callback.onSuccess(posts);
            }
        } catch (Exception e) {
            if (callback != null) {
                callback.onFailure("加载热门帖子失败: " + e.getMessage());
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