package com.example.mytieba.profile.data;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public abstract class CreationCenter {
    public static final int TYPE_POST = 1;     // 贴子创作中心
    public static final int TYPE_VIDEO = 2;    // 视频号创作中心

    public abstract int getType();
    public abstract RecyclerView.ViewHolder createViewHolder (@NonNull LayoutInflater inflater, @NonNull ViewGroup parent);
    public abstract void bindViewHolder (@NonNull RecyclerView.ViewHolder holder);

    protected void setupCardWidth(View view) {
        int screenWidth = view.getResources().getDisplayMetrics().widthPixels;
        ViewGroup.LayoutParams params = view.getLayoutParams();
        if (params != null) {
            params.width = (int) (screenWidth * (float) 0.7);
            view.setLayoutParams(params);
        }
    }
}
