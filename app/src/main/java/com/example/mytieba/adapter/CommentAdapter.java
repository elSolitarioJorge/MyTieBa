package com.example.mytieba.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mytieba.utils.ImageLoader;
import com.example.mytieba.data.Comment;
import com.example.mytieba.data.CommentDisplayData;
import com.example.mytieba.data.User;
import com.example.mytieba.databinding.ItemCommentBinding;
import com.example.mytieba.utils.CountFormatter;
import com.example.mytieba.utils.DateUtils;

import java.util.List;

public class CommentAdapter extends RecyclerView.Adapter<CommentAdapter.CommentViewHolder> {

    private List<CommentDisplayData> comments;

    public void setComments(List<CommentDisplayData> newComments) {
        List<CommentDisplayData> oldComments = this.comments;
        DiffUtil.DiffResult result = DiffUtil.calculateDiff(new CommentDiffCallback(oldComments, newComments), false);
        this.comments = newComments;
        result.dispatchUpdatesTo(this);
    }


    @NonNull
    @Override
    public CommentAdapter.CommentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ItemCommentBinding binding = ItemCommentBinding.inflate(inflater, parent, false);
        return new CommentViewHolder(binding);
    }


    @Override
    public void onBindViewHolder(@NonNull CommentAdapter.CommentViewHolder holder, int position) {
        Comment comment = comments.get(position).getComment();
        User user = comments.get(position).getUser();
        ImageLoader.load(user.getAvatar(), holder.binding.ivAvatar);

        holder.binding.tvUserName.setText(user.getName());
        holder.binding.tvCommentIp.setText(comment.getIp());
        holder.binding.tvCommentDate.setText(DateUtils.formatToMonthDay(comment.getCreateTime()));
        holder.binding.tvCommentBody.setText(comment.getContent());
        holder.binding.tvFloor.setText(String.format("第%d楼", comment.getFloor()));
        holder.binding.tvEndorseCount.setText(comment.getEndorseCount() == 0 ? "赞" : CountFormatter.formatCount(comment.getEndorseCount()));
        List<Object> images = comment.getImageResIds();
        if (images != null) {
            holder.binding.ivCommentPic1.setVisibility(View.GONE);
            holder.binding.ivCommentPic2.setVisibility(View.GONE);
            holder.binding.ivCommentPic3.setVisibility(View.GONE);
            if (!images.isEmpty()) {
                ImageLoader.load(images.get(0), holder.binding.ivCommentPic1);
                holder.binding.ivCommentPic1.setVisibility(View.VISIBLE);
            }
            if (images.size() > 1) {
                ImageLoader.load(images.get(1), holder.binding.ivCommentPic2);
                holder.binding.ivCommentPic2.setVisibility(View.VISIBLE);
            }
            if (images.size() > 2) {
                ImageLoader.load(images.get(2), holder.binding.ivCommentPic3);
                holder.binding.ivCommentPic3.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override
    public void onBindViewHolder(@NonNull CommentAdapter.CommentViewHolder holder, int position, @NonNull List<Object> payloads) {
        if (!payloads.isEmpty() && payloads.get(0) instanceof ChangePayload) {
            ChangePayload cp = (ChangePayload) payloads.get(0);
            Comment comment = comments.get(position).getComment();
            if (cp.contentChanged) {
                holder.binding.tvCommentBody.setText(comment.getContent());
            }
            if (cp.endorseChanged) {
                holder.binding.tvEndorseCount.setText(comment.getEndorseCount() == 0 ? "赞" : CountFormatter.formatCount(comment.getEndorseCount()));
            }
        } else {
            super.onBindViewHolder(holder, position, payloads);
        }
    }


    @Override
    public int getItemCount() {
        return comments == null ? 0 : comments.size();
    }

    public static class CommentViewHolder extends RecyclerView.ViewHolder {
        private final ItemCommentBinding binding;

        public CommentViewHolder(ItemCommentBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    private static class CommentDiffCallback extends DiffUtil.Callback {
        private final List<CommentDisplayData> oldList;
        private final List<CommentDisplayData> newList;

        CommentDiffCallback(List<CommentDisplayData> oldList, List<CommentDisplayData> newList) {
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
            String oldId = oldList.get(oldItemPosition).getComment().getId();
            String newId = newList.get(newItemPosition).getComment().getId();
            return oldId != null && oldId.equals(newId);
        }

        @Override
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            Comment o = oldList.get(oldItemPosition).getComment();
            Comment n = newList.get(newItemPosition).getComment();
            User ou = oldList.get(oldItemPosition).getUser();
            User nu = newList.get(newItemPosition).getUser();
            return safeEq(o.getContent(), n.getContent()) &&
                    o.getEndorseCount() == n.getEndorseCount() &&
                    safeEq(ou != null ? ou.getName() : null, nu != null ? nu.getName() : null);
        }

        @Override
        public Object getChangePayload(int oldItemPosition, int newItemPosition) {
            Comment o = oldList.get(oldItemPosition).getComment();
            Comment n = newList.get(newItemPosition).getComment();
            ChangePayload cp = new ChangePayload();
            cp.contentChanged = !safeEq(o.getContent(), n.getContent());
            cp.endorseChanged = o.getEndorseCount() != n.getEndorseCount();
            return cp.hasAny() ? cp : null;
        }

        private boolean safeEq(Object a, Object b) {
            return a == b || (a != null && a.equals(b));
        }
    }

    private static class ChangePayload {
        boolean contentChanged;
        boolean endorseChanged;

        boolean hasAny() {
            return contentChanged || endorseChanged;
        }
    }
}
