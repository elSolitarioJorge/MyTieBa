package com.example.mytieba.postdetail.presenter;

import com.example.mytieba.base.BasePresenterImpl;
import com.example.mytieba.data.Comment;
import com.example.mytieba.data.CommentDisplayData;
import com.example.mytieba.data.User;
import com.example.mytieba.postdetail.contract.IPostDetailContract;
import com.example.mytieba.postdetail.model.IPostDetailModel;

import java.util.ArrayList;
import java.util.List;

public class IPostDetailPresenter extends BasePresenterImpl<IPostDetailContract.View>
        implements IPostDetailContract.Presenter {
    private final IPostDetailContract.Model model;
    private String currentPostId;

    public IPostDetailPresenter(String currentPostId) {
        this.model = new IPostDetailModel();
        this.currentPostId = currentPostId;
    }
    public IPostDetailPresenter(String currentPostId, IPostDetailContract.Model model) {
        this.model = model != null ? model : new IPostDetailModel();
        this.currentPostId = currentPostId;
    }

    @Override
    public void loadCommentList(String postId) {
        if (isViewAttached()) {
            mView.showLoading();
        }

        model.loadCommentsByPost(postId, new IPostDetailContract.OnLoadCommentsCallback() {
            @Override
            public void onSuccess(List<Comment> comments) {
                List<CommentDisplayData> data = new ArrayList<>();
                if (comments != null) {
                    for (Comment comment : comments) {
                        User user = model.getUserById(comment.getAuthorId());
                        data.add(new CommentDisplayData(comment, user));
                    }
                }
                if (isViewAttached()) {
                    mView.hideLoading();
                    if (comments == null || comments.isEmpty()) {
                        mView.showEmptyComments();
                    } else {
                        mView.showCommentList(data);
                    }
                }
            }

            @Override
            public void onFailure(String message) {
                if (isViewAttached()) {
                    mView.hideLoading();
                    mView.showError(message);
                }
            }
        });
    }


    @Override
    public void start() {
        loadCommentList(currentPostId);
    }

    @Override
    public void destroy() {
        super.destroy();
    }
}
