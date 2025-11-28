package com.example.mytieba.home.recommend.all.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mytieba.MainActivity;
import com.example.mytieba.adapter.PostRecommendAdapter;
import com.example.mytieba.data.Forum;
import com.example.mytieba.data.PostDisplayData;
import com.example.mytieba.databinding.FragmentAllBinding;
import com.example.mytieba.forumhome.ForumHomeFragment;
import com.example.mytieba.home.recommend.all.contract.IAllContract;
import com.example.mytieba.home.recommend.all.presenter.IAllPresenter;
import com.example.mytieba.postdetail.view.PostDetailFragment;

import java.util.List;

public class AllFragment extends Fragment implements IAllContract.View {
    private static final String TAG = "AllFragment";
    private FragmentAllBinding binding;
    private IAllPresenter presenter;
    private PostRecommendAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAllBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initView();
        initPresenter();
    }

    private void initView() {
        initRecyclerView();
    }

    private void initRecyclerView() {
        RecyclerView recyclerView = binding.rvPosts;
        adapter = new PostRecommendAdapter(new PostRecommendAdapter.OnItemClickListener() {
            @Override
            public void onForumInfoClick(String forumId) {
                presenter.onForumClick(forumId);
            }

            @Override
            public void onContentInfoClick(PostDisplayData data) {
                presenter.onPostClick(data);
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);
        recyclerView.setNestedScrollingEnabled(true);
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            if (presenter != null) {
                presenter.destroy();
            }
        } catch (Exception ignored) {
        }
        binding = null;
    }

    private void initPresenter() {
        presenter = new IAllPresenter();
        presenter.attachView(this);
        presenter.start();
    }


    @Override
    public void showPostList(List<PostDisplayData> data) {
        try {
            if (adapter != null) {
                adapter.setPosts(data != null ? data : java.util.Collections.emptyList());
            }
        } catch (Exception e) {
            showError("渲染帖子列表失败: " + e.getMessage());
        }
    }

    @Override
    public void navigateToForum(Forum forum) {
        try {
            if (forum == null) {
                showError("跳转失败：论坛数据为空");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putSerializable("forum_data", forum);
            ForumHomeFragment fragment = new ForumHomeFragment();
            fragment.setArguments(bundle);
            ((MainActivity) requireContext()).switchFragment(fragment, true);
        } catch (Exception e) {
            showError("跳转论坛主页失败: " + e.getMessage());
        }
    }

    @Override
    public void navigateToPostDetail(PostDisplayData data) {
        try {
            if (data == null) {
                showError("跳转失败：帖子数据为空");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putSerializable("post_data", data);
            PostDetailFragment fragment = new PostDetailFragment();
            fragment.setArguments(bundle);
            ((MainActivity) requireContext()).switchFragment(fragment, true);
        } catch (Exception e) {
            showError("跳转帖子详情失败: " + e.getMessage());
        }
    }

    @Override
    public void showEmpty() {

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
