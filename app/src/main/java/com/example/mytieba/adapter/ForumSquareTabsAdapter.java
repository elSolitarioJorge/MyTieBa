package com.example.mytieba.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mytieba.databinding.ItemSquareTabBinding;

import java.util.List;

public class ForumSquareTabsAdapter
        extends RecyclerView.Adapter<ForumSquareTabsAdapter.ForumSquareTabsViewHolder> {

    private List<String> tabs;
    private int selectedPos = 0;

    public ForumSquareTabsAdapter(List<String> tabs) {
        this.tabs = tabs;
    }

    public void setTabs(List<String> newTabs) {
        List<String> oldTabs = this.tabs;
        DiffUtil.DiffResult result = DiffUtil.calculateDiff(new TabsDiffCallback(oldTabs, newTabs), false);
        this.tabs = newTabs;
        result.dispatchUpdatesTo(this);
    }

    @NonNull
    @Override
    public ForumSquareTabsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ItemSquareTabBinding binding = ItemSquareTabBinding.inflate(inflater, parent, false);
        return new ForumSquareTabsViewHolder(binding);
    }


    @Override
    public void onBindViewHolder(@NonNull ForumSquareTabsViewHolder holder, int position) {
        holder.binding.tvTab.setText(tabs.get(position));

        boolean isSelected = position == selectedPos;

        if (isSelected) {
            holder.binding.getRoot().setBackgroundColor(Color.WHITE);
            holder.binding.tvTab.setTextColor(Color.BLACK);
        } else {
            holder.binding.getRoot().setBackgroundColor(Color.parseColor("#F6F3F3"));
            holder.binding.tvTab.setTextColor(Color.parseColor("#8A8A8A"));
        }

        holder.itemView.setOnClickListener(v -> {
            int oldPos = selectedPos;
            selectedPos = holder.getAdapterPosition();

            notifyItemChanged(oldPos);
            notifyItemChanged(selectedPos);
        });
    }

    @Override
    public int getItemCount() {
        return tabs == null ? 0 : tabs.size();
    }

    public static class ForumSquareTabsViewHolder extends RecyclerView.ViewHolder {
        private ItemSquareTabBinding binding;

        public ForumSquareTabsViewHolder(ItemSquareTabBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    private static class TabsDiffCallback extends DiffUtil.Callback {
        private final List<String> oldList;
        private final List<String> newList;

        TabsDiffCallback(List<String> oldList, List<String> newList) {
            this.oldList = oldList != null ? oldList : java.util.Collections.emptyList();
            this.newList = newList != null ? newList : java.util.Collections.emptyList();
        }

        @Override
        public int getOldListSize() {
            return oldList.size();
        }

        @Override
        public int getNewListSize() {
            return newList.size();
        }

        @Override
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            String o = oldList.get(oldItemPosition);
            String n = newList.get(newItemPosition);
            return o != null && o.equals(n);
        }

        @Override
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            return areItemsTheSame(oldItemPosition, newItemPosition);
        }

        @Override
        public Object getChangePayload(int oldItemPosition, int newItemPosition) {
            return null;
        }
    }
}
