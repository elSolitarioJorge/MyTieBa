package com.example.mytieba.base;

public abstract class BasePresenterImpl<V extends BaseView> implements BasePresenter {

    protected V mView;

    public void attachView(V view) {
        this.mView = view;
    }

    public void detachView() {
        this.mView = null;
    }

    protected boolean isViewAttached() {
        return mView != null;
    }

    @Override
    public void destroy() {
        detachView();
    }
}
