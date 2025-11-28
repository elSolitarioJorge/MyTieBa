package com.example.mytieba.profile.data;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mytieba.databinding.ItemCreationCenterPostBinding;

// 帖子创作中心数据
public class PostCreationCenter extends CreationCenter {
    private int yesterdayViews;       // 昨日新增浏览
    private int yesterdayLikes;       // 昨日新增点赞
    private int yesterdayComments;    // 昨日新增评论


    public PostCreationCenter(int yesterdayViews, int yesterdayLikes, int yesterdayComments) {
        this.yesterdayViews = yesterdayViews;
        this.yesterdayLikes = yesterdayLikes;
        this.yesterdayComments = yesterdayComments;
    }

    @Override
    public int getType() {
        return TYPE_POST;
    }

    @Override
    public RecyclerView.ViewHolder createViewHolder(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent) {
        ItemCreationCenterPostBinding binding = ItemCreationCenterPostBinding.inflate(inflater, parent, false);
        return new PostCreationCenterViewHolder(binding);
    }

    @Override
    public void bindViewHolder(@NonNull RecyclerView.ViewHolder holder) {
        PostCreationCenterViewHolder viewHolder = (PostCreationCenterViewHolder) holder;
        viewHolder.binding.tvCountViews.setText(String.valueOf(yesterdayViews));
        viewHolder.binding.tvCountLikesPost.setText(String.valueOf(yesterdayLikes));
        viewHolder.binding.tvCountComments.setText(String.valueOf(yesterdayComments));

        setupCardWidth(viewHolder.binding.getRoot());
    }

    static class PostCreationCenterViewHolder extends RecyclerView.ViewHolder {
        private final ItemCreationCenterPostBinding binding;

        PostCreationCenterViewHolder(ItemCreationCenterPostBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    public int getYesterdayViews() {
        return yesterdayViews;
    }

    public void setYesterdayViews(int yesterdayViews) {
        this.yesterdayViews = yesterdayViews;
    }

    public int getYesterdayLikes() {
        return yesterdayLikes;
    }

    public void setYesterdayLikes(int yesterdayLikes) {
        this.yesterdayLikes = yesterdayLikes;
    }

    public int getYesterdayComments() {
        return yesterdayComments;
    }

    public void setYesterdayComments(int yesterdayComments) {
        this.yesterdayComments = yesterdayComments;
    }
}
