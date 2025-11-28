package com.example.mytieba.forum.presenter;

import android.os.Handler;
import android.os.Looper;

import com.example.mytieba.base.BasePresenterImpl;
import com.example.mytieba.data.Forum;
import com.example.mytieba.forum.contract.ForumContract;
import com.example.mytieba.forum.model.ForumModel;

import java.util.List;

public class ForumPresenter extends BasePresenterImpl<ForumContract.View>
        implements ForumContract.Presenter{

    private final ForumContract.Model model;
    public ForumPresenter() {
        this.model = new ForumModel();
    }
    public ForumPresenter(ForumContract.Model model) { this.model = model != null ? model : new ForumModel(); }
    @Override
    public void loadData() {
        if (isViewAttached()) {
            mView.showLoading();
        }

        model.loadForums(new ForumContract.OnLoadForumsCallback() {
            @Override
            public void onSuccess(List<Forum> forums) {
                if (isViewAttached()) {
                    mView.hideLoading();
                    mView.showForumList(forums != null ? forums : List.of());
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
        loadData();
    }
}
