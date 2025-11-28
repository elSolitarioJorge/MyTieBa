package com.example.mytieba.postdetail.contract;

import com.example.mytieba.base.BasePresenter;
import com.example.mytieba.base.BaseView;
import com.example.mytieba.data.Comment;
import com.example.mytieba.data.CommentDisplayData;
import com.example.mytieba.data.User;

import java.util.List;

public interface IPostDetailContract {

    interface View extends BaseView {
        void showCommentList(List<CommentDisplayData> comments);

        void showEmptyComments();
    }

    interface Presenter extends BasePresenter {
        void loadCommentList(String postId);
    }

    interface Model {
        void loadCommentsByPost(String postId, OnLoadCommentsCallback callback);
        User getUserById(String userId);
    }

    interface OnLoadCommentsCallback {
        void onSuccess(List<Comment> comments);
        void onFailure(String message);
    }
}
