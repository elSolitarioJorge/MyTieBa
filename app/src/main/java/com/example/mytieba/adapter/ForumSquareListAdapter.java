package com.example.mytieba.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.mytieba.data.Forum;
import com.example.mytieba.databinding.ItemSquareListBinding;
import com.example.mytieba.utils.CountFormatter;

import java.util.List;

public class ForumSquareListAdapter
        extends RecyclerView.Adapter<ForumSquareListAdapter.ForumSquareListViewHolder> {

    private List<Forum> forumList;

    public ForumSquareListAdapter(List<Forum> forumList) {
        this.forumList = forumList;
    }

    public void setForumList(List<Forum> newList) {
        List<Forum> oldList = this.forumList;
        DiffUtil.DiffResult result = DiffUtil.calculateDiff(new ForumDiffCallback(oldList, newList), false);
        this.forumList = newList;
        result.dispatchUpdatesTo(this);
    }

    @NonNull
    @Override
    public ForumSquareListViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ItemSquareListBinding binding = ItemSquareListBinding.inflate(inflater, parent, false);
        return new ForumSquareListViewHolder(binding);
    }


    @Override
    public void onBindViewHolder(@NonNull ForumSquareListViewHolder holder, int position) {
        Forum forum = forumList.get(position);
        Glide.with(holder.itemView.getContext())
                .load(forum.getAvatar())
                .into(holder.binding.ivAvatar);
        holder.binding.tvName.setText(forum.getName());
        holder.binding.tvFollowCount.setText(String.format("关注 %s", CountFormatter.formatCount(forum.getMemberCount())));
        holder.binding.tvPostCount.setText(String.format("帖子 %s", CountFormatter.formatCount(forum.getPostCount())));
    }


    @Override
    public int getItemCount() {
        return forumList == null ? 0 : forumList.size();
    }

    public static class ForumSquareListViewHolder extends RecyclerView.ViewHolder {

        private ItemSquareListBinding binding;

        public ForumSquareListViewHolder(ItemSquareListBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    private static class ForumDiffCallback extends DiffUtil.Callback {
        private final List<Forum> oldList;
        private final List<Forum> newList;

        ForumDiffCallback(List<Forum> oldList, List<Forum> newList) {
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
            String oid = oldList.get(oldItemPosition).getId();
            String nid = newList.get(newItemPosition).getId();
            return oid != null && oid.equals(nid);
        }

        @Override
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            Forum o = oldList.get(oldItemPosition);
            Forum n = newList.get(newItemPosition);
            return safeEq(o.getName(), n.getName()) &&
                    o.getMemberCount() == n.getMemberCount() &&
                    o.getPostCount() == n.getPostCount();
        }

        @Override
        public Object getChangePayload(int oldItemPosition, int newItemPosition) {
            return null;
        }

        private boolean safeEq(Object a, Object b) {
            return a == b || (a != null && a.equals(b));
        }
    }
}
