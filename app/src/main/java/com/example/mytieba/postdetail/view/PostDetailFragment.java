package com.example.mytieba.postdetail.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mytieba.adapter.CommentAdapter;
import com.example.mytieba.data.CommentDisplayData;
import com.example.mytieba.data.Forum;
import com.example.mytieba.data.Post;
import com.example.mytieba.data.PostDisplayData;
import com.example.mytieba.data.User;
import com.example.mytieba.databinding.FragmentPostDetailBinding;
import com.example.mytieba.postdetail.contract.IPostDetailContract;
import com.example.mytieba.postdetail.presenter.IPostDetailPresenter;
import com.example.mytieba.utils.DateUtils;
import com.example.mytieba.utils.ImageLoader;

import java.util.List;

public class PostDetailFragment extends Fragment implements IPostDetailContract.View {
    private FragmentPostDetailBinding binding;
    private static final String TAG = "PostDetailFragment";
    private CommentAdapter adapter;
    private PostDisplayData data;
    private IPostDetailPresenter presenter;


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            data = (PostDisplayData) getArguments().getSerializable("post_data");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentPostDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        initView();
        initPresenter();
    }

    private void initView() {
        initPostInfo();
        initRecyclerView();
    }

    private void initPresenter() {
        presenter = new IPostDetailPresenter(data.getPost().getId());
        presenter.attachView(this);
        presenter.start();
    }

    private void initPostInfo() {
        Post post = data.getPost();
        Forum forum = data.getForum();
        User user = data.getUser();
        ImageLoader.load(user.getAvatar(), binding.ivAuthorAvatar);
        binding.tvAuthorName.setText(user.getName());
        binding.tvPostDate.setText(DateUtils.formatToMonthDay(post.getPostTime()));
        binding.tvPostIp.setText(String.format("IP属地:%s", post.getIp()));
        binding.tvContentTitle.setText(post.getContentTitle());
        binding.tvContentBody.setText(post.getContentBody());
        List<Object> images = post.getImageResIds();
        if (images != null) {
            binding.ivPic1.setVisibility(View.GONE);
            binding.ivPic2.setVisibility(View.GONE);
            binding.ivPic3.setVisibility(View.GONE);
            if (!images.isEmpty()) {
                ImageLoader.load(images.get(0), binding.ivPic1);
                binding.ivPic1.setVisibility(View.VISIBLE);
            }
            if (images.size() > 1) {
                ImageLoader.load(images.get(1), binding.ivPic2);
                binding.ivPic2.setVisibility(View.VISIBLE);
            }
            if (images.size() > 2) {
                ImageLoader.load(images.get(2), binding.ivPic3);
                binding.ivPic3.setVisibility(View.VISIBLE);
            }
        }
    }

    private void initRecyclerView() {
        RecyclerView recyclerView = binding.rvComments;
        adapter = new CommentAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);

        recyclerView.setNestedScrollingEnabled(true);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void showCommentList(List<CommentDisplayData> comments) {
        adapter.setComments(comments);
    }

    @Override
    public void showEmptyComments() {

    }


    @Override
    public void showLoading() {

    }


    @Override
    public void hideLoading() {

    }

    @Override
    public void showError(String message) {

    }


    @Override
    public void showSuccess(String message) {

    }
}
