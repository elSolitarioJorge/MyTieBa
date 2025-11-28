package com.example.mytieba.forum.contract;

import com.example.mytieba.base.BasePresenter;
import com.example.mytieba.base.BaseView;
import com.example.mytieba.data.Forum;
import com.example.mytieba.data.Post;

import java.util.List;

public interface ForumContract {
    interface View extends BaseView {
        void showForumList(List<Forum> data);
    }

    interface Presenter extends BasePresenter {
        void loadData();
    }

    interface Model {
        void loadForums(OnLoadForumsCallback callback);
    }

    interface OnLoadForumsCallback {
        void onSuccess(List<Forum> forums);
        void onFailure(String message);
    }
}
