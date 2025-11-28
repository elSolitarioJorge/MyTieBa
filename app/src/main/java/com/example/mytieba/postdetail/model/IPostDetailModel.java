package com.example.mytieba.postdetail.model;

import com.example.mytieba.data.DataRepository;
import com.example.mytieba.data.Comment;
import com.example.mytieba.data.User;
import com.example.mytieba.postdetail.contract.IPostDetailContract;

import java.util.List;

public class IPostDetailModel implements IPostDetailContract.Model {
    private final DataRepository repository = new DataRepository();

    @Override
    public void loadCommentsByPost(String postId, IPostDetailContract.OnLoadCommentsCallback callback) {
        try {
            List<Comment> comments = repository.getCommentsByPost(postId);
            if (callback != null) {
                callback.onSuccess(comments);
            }
        } catch (Exception e) {
            if (callback != null) {
                callback.onFailure("加载评论失败: " + e.getMessage());
            }
        }
    }

    @Override
    public User getUserById(String userId) {
        return repository.getUserById(userId);
    }
}