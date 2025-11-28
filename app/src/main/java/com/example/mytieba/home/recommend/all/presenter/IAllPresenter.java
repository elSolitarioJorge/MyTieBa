package com.example.mytieba.home.recommend.all.presenter;

import com.example.mytieba.base.BasePresenterImpl;
import com.example.mytieba.data.Forum;
import com.example.mytieba.data.Post;
import com.example.mytieba.data.PostDisplayData;
import com.example.mytieba.data.User;
import com.example.mytieba.home.recommend.all.contract.IAllContract;
import com.example.mytieba.home.recommend.all.model.IAllModel;

import java.util.ArrayList;
import java.util.List;

public class IAllPresenter extends BasePresenterImpl<IAllContract.View>
        implements IAllContract.Presenter {

    private final IAllContract.Model model;

    public IAllPresenter() {
        this.model = new IAllModel();
    }

    public IAllPresenter(IAllContract.Model model) {
        this.model = model != null ? model : new IAllModel();
    }

    @Override
    public void loadData() {
        if (isViewAttached()) {
            mView.showLoading();
        }

        model.loadHomePosts(new IAllContract.OnLoadPostsCallback() {
            @Override
            public void onSuccess(List<Post> posts) {
                List<PostDisplayData> data = new ArrayList<>();
                if (posts != null) {
                    for (Post post : posts) {
                        Forum forum = model.getForumById(post.getForumId());
                        User user = model.getUserById(post.getAuthorId());
                        data.add(new PostDisplayData(post, forum, user));
                    }
                }
                if (isViewAttached()) {
                    mView.hideLoading();
                    if (posts == null || posts.isEmpty()) {
                        mView.showEmpty();
                    } else {
                        mView.showPostList(data);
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
    public void refresh() {
        loadData();
    }

    @Override
    public void onForumClick(String forumId) {
        Forum forum = model.getForumById(forumId);
        if (forum != null && isViewAttached()) {
            mView.navigateToForum(forum);
        }
    }

    @Override
    public void onPostClick(PostDisplayData data) {
        if (isViewAttached()) {
            mView.navigateToPostDetail(data);
        }
    }


    @Override
    public void start() {
        loadData();
    }
}
