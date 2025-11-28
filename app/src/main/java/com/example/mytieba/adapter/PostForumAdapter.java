package com.example.mytieba.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mytieba.utils.ImageLoader;
import com.example.mytieba.data.Forum;
import com.example.mytieba.data.Post;
import com.example.mytieba.data.PostDisplayData;
import com.example.mytieba.data.User;
import com.example.mytieba.databinding.ItemPostForumBinding;
import com.example.mytieba.utils.CountFormatter;

import java.util.List;

public class PostForumAdapter extends RecyclerView.Adapter<PostForumAdapter.PostForumViewHolder> {

    private List<PostDisplayData> data;
    private OnItemClickListener listener;

    public PostForumAdapter() {
    }

    public PostForumAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public PostForumAdapter(List<PostDisplayData> data, OnItemClickListener listener) {
        this.data = data;
        this.listener = listener;
    }

    public void setPosts(List<PostDisplayData> newData) {
        List<PostDisplayData> oldData = this.data;
        DiffUtil.DiffResult result = DiffUtil.calculateDiff(new PostDiffCallback(oldData, newData), false);
        this.data = newData;
        result.dispatchUpdatesTo(this);
    }


    @NonNull
    @Override
    public PostForumViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ItemPostForumBinding binding = ItemPostForumBinding.inflate(inflater, parent, false);
        return new PostForumViewHolder(binding);
    }


    @Override
    public void onBindViewHolder(@NonNull PostForumViewHolder holder, int position) {
        Post post = data.get(position).getPost();
        Forum forum = data.get(position).getForum();
        User user = data.get(position).getUser();
        ImageLoader.load(user.getAvatar(), holder.binding.ivAvatar);

        holder.binding.tvNameUser.setText(user.getName());
        holder.binding.tvContentTitle.setText(post.getContentTitle());
        holder.binding.tvContentBody.setText(post.getContentBody());
        holder.binding.tvRetweetCount.setText(post.getRetweetCount() == 0 ? "转发" : CountFormatter.formatCount(post.getRetweetCount()));
        holder.binding.tvCommentCount.setText(post.getCommentCount() == 0 ? "评论" : CountFormatter.formatCount(post.getCommentCount()));
        holder.binding.tvEndorseCount.setText(post.getEndorseCount() == 0 ? "点赞" : CountFormatter.formatCount(post.getEndorseCount()));
        List<Object> images = post.getImageResIds();
        if (images != null) {
            holder.binding.ivSinglePicture.setVisibility(View.GONE);
            holder.binding.ivPicture1.setVisibility(View.GONE);
            holder.binding.ivPicture2.setVisibility(View.GONE);
            holder.binding.ivPicture3.setVisibility(View.GONE);
            if (!images.isEmpty()) {
                if (images.size() == 1) {
                    ImageLoader.load(images.get(0), holder.binding.ivSinglePicture);

                    holder.binding.ivSinglePicture.setVisibility(View.VISIBLE);
                } else {
                    ImageLoader.load(images.get(0), holder.binding.ivPicture1);
                    ImageLoader.load(images.get(1), holder.binding.ivPicture2);
                    holder.binding.ivPicture1.setVisibility(View.VISIBLE);
                    holder.binding.ivPicture2.setVisibility(View.VISIBLE);

                    if (images.size() > 2) {
                        ImageLoader.load(images.get(2), holder.binding.ivPicture3);
                        holder.binding.ivPicture3.setVisibility(View.VISIBLE);
                    }
                }
            }
        }
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(data.get(position));
            }
        });


        holder.itemView.setOnLongClickListener(v -> true);
    }

    @Override
    public void onBindViewHolder(@NonNull PostForumViewHolder holder, int position, @NonNull List<Object> payloads) {
        if (!payloads.isEmpty() && payloads.get(0) instanceof ChangePayload) {
            ChangePayload cp = (ChangePayload) payloads.get(0);
            Post post = data.get(position).getPost();
            if (cp.titleChanged) {
                holder.binding.tvContentTitle.setText(post.getContentTitle());
            }
            if (cp.bodyChanged) {
                holder.binding.tvContentBody.setText(post.getContentBody());
            }
            if (cp.retweetChanged) {
                holder.binding.tvRetweetCount.setText(post.getRetweetCount() == 0 ? "转发" : CountFormatter.formatCount(post.getRetweetCount()));
            }
            if (cp.commentChanged) {
                // 此布局没有评论计数视图，若有可同样更新
            }
            if (cp.endorseChanged) {
                holder.binding.tvEndorseCount.setText(post.getEndorseCount() == 0 ? "点赞" : CountFormatter.formatCount(post.getEndorseCount()));
            }
        } else {
            super.onBindViewHolder(holder, position, payloads);
        }
    }


    @Override
    public int getItemCount() {
        return data == null ? 0 : data.size();
    }

    public interface OnItemClickListener {
        void onItemClick(PostDisplayData data);
    }

    public static class PostForumViewHolder extends RecyclerView.ViewHolder {
        private final ItemPostForumBinding binding;

        public PostForumViewHolder(ItemPostForumBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    private static class PostDiffCallback extends DiffUtil.Callback {
        private final List<PostDisplayData> oldList;
        private final List<PostDisplayData> newList;

        PostDiffCallback(List<PostDisplayData> oldList, List<PostDisplayData> newList) {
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
            String oldId = oldList.get(oldItemPosition).getPost().getId();
            String newId = newList.get(newItemPosition).getPost().getId();
            return oldId != null && oldId.equals(newId);
        }

        @Override
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            PostDisplayData o = oldList.get(oldItemPosition);
            PostDisplayData n = newList.get(newItemPosition);
            Post op = o.getPost();
            Post np = n.getPost();
            Forum of = o.getForum();
            Forum nf = n.getForum();
            User ou = o.getUser();
            User nu = n.getUser();
            boolean postEqual = safeEq(op.getContentTitle(), np.getContentTitle()) &&
                    safeEq(op.getContentBody(), np.getContentBody()) &&
                    op.getRetweetCount() == np.getRetweetCount() &&
                    op.getCommentCount() == np.getCommentCount() &&
                    op.getEndorseCount() == np.getEndorseCount() &&
                    op.isEndorse() == np.isEndorse();
            boolean forumEqual = of != null && nf != null && safeEq(of.getName(), nf.getName());
            boolean userEqual = ou != null && nu != null && safeEq(ou.getName(), nu.getName());
            return postEqual && forumEqual && userEqual;
        }

        @Override
        public Object getChangePayload(int oldItemPosition, int newItemPosition) {
            PostDisplayData o = oldList.get(oldItemPosition);
            PostDisplayData n = newList.get(newItemPosition);
            Post op = o.getPost();
            Post np = n.getPost();
            ChangePayload cp = new ChangePayload();
            cp.titleChanged = !safeEq(op.getContentTitle(), np.getContentTitle());
            cp.bodyChanged = !safeEq(op.getContentBody(), np.getContentBody());
            cp.retweetChanged = op.getRetweetCount() != np.getRetweetCount();
            cp.commentChanged = op.getCommentCount() != np.getCommentCount();
            cp.endorseChanged = op.getEndorseCount() != np.getEndorseCount() || op.isEndorse() != np.isEndorse();
            return cp.hasAny() ? cp : null;
        }

        private boolean safeEq(Object a, Object b) {
            return a == b || (a != null && a.equals(b));
        }
    }

    private static class ChangePayload {
        boolean titleChanged;
        boolean bodyChanged;
        boolean retweetChanged;
        boolean commentChanged;
        boolean endorseChanged;

        boolean hasAny() {
            return titleChanged || bodyChanged || retweetChanged || commentChanged || endorseChanged;
        }
    }
}
