package com.example.mytieba.forumhome.hot.contract;

import com.example.mytieba.base.BasePresenter;
import com.example.mytieba.base.BaseView;
import com.example.mytieba.data.Forum;
import com.example.mytieba.data.Post;
import com.example.mytieba.data.PostDisplayData;
import com.example.mytieba.data.User;

import java.util.List;

public interface IForumHotContract {
    interface View extends BaseView {
        void showPostList(List<PostDisplayData> data);
        void showEmpty();
        void navigateToPostDetail(PostDisplayData data);
    }

    interface Presenter extends BasePresenter {
        void loadData(String forumId);

        void refresh();

        void onPostClick(PostDisplayData data);
    }

    interface Model {
        void loadPostsByForum(String forumId, OnLoadPostsCallback callback);
        Forum getForumById(String forumId);
        User getUserById(String userId);
    }

    interface OnLoadPostsCallback {
        void onSuccess(List<Post> posts);
        void onFailure(String message);
    }
}
