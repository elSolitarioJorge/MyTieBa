package com.example.mytieba.forumhome.hot.presenter;

import com.example.mytieba.base.BasePresenterImpl;
import com.example.mytieba.data.Forum;
import com.example.mytieba.data.Post;
import com.example.mytieba.data.PostDisplayData;
import com.example.mytieba.data.User;
import com.example.mytieba.forumhome.hot.contract.IForumHotContract;
import com.example.mytieba.forumhome.hot.model.IForumHotModel;

import java.util.ArrayList;
import java.util.List;

public class IForumHotPresenter extends BasePresenterImpl<IForumHotContract.View>
        implements IForumHotContract.Presenter{

    private final IForumHotContract.Model model;
    private String currentForumId;
    public IForumHotPresenter(String forumId) {
        this.model = new IForumHotModel();
        this.currentForumId = forumId;
    }
    public IForumHotPresenter(String forumId, IForumHotContract.Model model) {
        this.model = model != null ? model : new IForumHotModel();
        this.currentForumId = forumId;
    }

    @Override
    public void loadData(String forumId) {
        if (isViewAttached()) {
            mView.showLoading();
        }

        model.loadPostsByForum(forumId, new IForumHotContract.OnLoadPostsCallback() {
            @Override
            public void onSuccess(List<Post> posts) {
                Forum forum = model.getForumById(forumId);
                List<PostDisplayData> data = new ArrayList<>();
                if (posts != null) {
                    for (Post post : posts) {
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
        loadData(currentForumId);
    }

    @Override
    public void onPostClick(PostDisplayData data) {
        if (isViewAttached()) {
            mView.navigateToPostDetail(data);
        }
    }


    @Override
    public void start() {
        loadData(currentForumId);
    }

    @Override
    public void destroy() {
        super.destroy();
    }
}
