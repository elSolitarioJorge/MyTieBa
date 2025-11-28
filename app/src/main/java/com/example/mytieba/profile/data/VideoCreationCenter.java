package com.example.mytieba.profile.data;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mytieba.databinding.ItemCreationCenterVideoBinding;

// 视频号创作中心数据
public class VideoCreationCenter extends CreationCenter {
    private int yesterdayPlays;       // 昨日播放
    private int yesterdayValidPlays;  // 昨日有效播放
    private int yesterdayLikes;       // 昨日视频点赞

    public VideoCreationCenter(int yesterdayPlays, int yesterdayValidPlays, int yesterdayLikes) {
        this.yesterdayPlays = yesterdayPlays;
        this.yesterdayValidPlays = yesterdayValidPlays;
        this.yesterdayLikes = yesterdayLikes;
    }

    @Override
    public int getType() {
        return TYPE_VIDEO;
    }

    @Override
    public RecyclerView.ViewHolder createViewHolder(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent) {
        ItemCreationCenterVideoBinding binding = ItemCreationCenterVideoBinding.inflate(inflater, parent, false);
        return new VideoCreationCenterViewHolder(binding);
    }

    @Override
    public void bindViewHolder(@NonNull RecyclerView.ViewHolder holder) {
        VideoCreationCenterViewHolder viewHolder = (VideoCreationCenterViewHolder) holder;
        viewHolder.binding.tvCountPlays.setText(String.valueOf(yesterdayPlays));
        viewHolder.binding.tvCountValidPlays.setText(String.valueOf(yesterdayValidPlays));
        viewHolder.binding.tvCountLikes.setText(String.valueOf(yesterdayLikes));

        setupCardWidth(viewHolder.binding.getRoot());
    }

    static class VideoCreationCenterViewHolder extends RecyclerView.ViewHolder {
        private final ItemCreationCenterVideoBinding binding;

        VideoCreationCenterViewHolder(ItemCreationCenterVideoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    public int getYesterdayPlays() {
        return yesterdayPlays;
    }

    public void setYesterdayPlays(int yesterdayPlays) {
        this.yesterdayPlays = yesterdayPlays;
    }

    public int getYesterdayValidPlays() {
        return yesterdayValidPlays;
    }

    public void setYesterdayValidPlays(int yesterdayValidPlays) {
        this.yesterdayValidPlays = yesterdayValidPlays;
    }

    public int getYesterdayLikes() {
        return yesterdayLikes;
    }

    public void setYesterdayLikes(int yesterdayLikes) {
        this.yesterdayLikes = yesterdayLikes;
    }
}
