package com.example.mytieba.base;

public interface BaseView {

    void showLoading();


    void hideLoading();


    void showError(String message);


    void showSuccess(String message);
}
