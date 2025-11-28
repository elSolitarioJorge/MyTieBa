package com.example.mytieba.adapter;


import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mytieba.profile.data.CreationCenter;

import java.util.ArrayList;
import java.util.List;

public class CardAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final String TAG = "CardAdapter";
    private final SparseArray<CreationCenter> typeCache = new SparseArray<>();
    private List<CreationCenter> items = new ArrayList<>();

    public void setItems(List<CreationCenter> newItems) {
        List<CreationCenter> oldItems = this.items != null ? this.items : new ArrayList<>();
        DiffUtil.DiffResult result = DiffUtil.calculateDiff(new CardDiffCallback(oldItems, newItems), false);
        this.items = newItems != null ? newItems : new ArrayList<>();
        buildTypeCache(this.items);
        result.dispatchUpdatesTo(this);
    }

    private void buildTypeCache(List<CreationCenter> items) {
        typeCache.clear();
        for (CreationCenter item : items) {
            int type = item.getType();
            if (typeCache.get(type) == null) {
                typeCache.put(type, item);
            }
        }
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        CreationCenter creator = typeCache.get(viewType);
        if (creator != null) {
            return creator.createViewHolder(inflater, parent);
        }
        throw new IllegalArgumentException("Unknown view type: " + viewType);
    }


    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        items.get(position).bindViewHolder(holder);
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position).getType();
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    private static class CardDiffCallback extends DiffUtil.Callback {
        private final List<CreationCenter> oldList;
        private final List<CreationCenter> newList;

        CardDiffCallback(List<CreationCenter> oldList, List<CreationCenter> newList) {
            this.oldList = oldList != null ? oldList : new ArrayList<>();
            this.newList = newList != null ? new ArrayList<>() : new ArrayList<>();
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
            return oldList.get(oldItemPosition).getType() == newList.get(newItemPosition).getType();
        }

        @Override
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            // 卡片内容由各子类型管理，无稳定比较字段，这里认为同类型即内容相同
            return true;
        }

        @Override
        public Object getChangePayload(int oldItemPosition, int newItemPosition) {
            return null;
        }
    }
}
