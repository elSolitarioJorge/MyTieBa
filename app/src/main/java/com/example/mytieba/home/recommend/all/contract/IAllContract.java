package com.example.mytieba.home.recommend.all.contract;

import com.example.mytieba.base.BasePresenter;
import com.example.mytieba.base.BaseView;
import com.example.mytieba.data.Forum;
import com.example.mytieba.data.Post;
import com.example.mytieba.data.PostDisplayData;
import com.example.mytieba.data.User;

import java.util.List;

public interface IAllContract {
    interface View extends BaseView {
        void showPostList(List<PostDisplayData> data);
        void navigateToForum(Forum forum);
        void navigateToPostDetail(PostDisplayData data);
        void showEmpty();
    }

    interface Presenter extends BasePresenter {
        void loadData();
        void refresh();
        void onForumClick(String forumId);
        void onPostClick(PostDisplayData data);
    }

    interface Model {
        void loadHomePosts(OnLoadPostsCallback callback);
        Forum getForumById(String forumId);
        User getUserById(String userId);
    }

    interface OnLoadPostsCallback {
        void onSuccess(List<Post> posts);
        void onFailure(String message);
    }
}
