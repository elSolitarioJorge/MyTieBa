package com.example.mytieba.forumhome.hot.view;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mytieba.MainActivity;
import com.example.mytieba.adapter.PostForumAdapter;
import com.example.mytieba.data.Forum;
import com.example.mytieba.data.PostDisplayData;
import com.example.mytieba.databinding.FragmentForumHotBinding;
import com.example.mytieba.forumhome.hot.contract.IForumHotContract;
import com.example.mytieba.forumhome.hot.presenter.IForumHotPresenter;
import com.example.mytieba.postdetail.view.PostDetailFragment;

import java.util.List;

public class ForumHotFragment extends Fragment implements IForumHotContract.View {
    private FragmentForumHotBinding binding;
    private IForumHotPresenter presenter;
    private PostForumAdapter adapter;
    private Forum forum;
    // 控制列表是否允许纵向滚动：仅在 BottomSheet 完全展开时开启
    private boolean scrollEnabled = false;
    // 触摸事件坐标缓存，用于判断滑动方向
    private float lastY = 0f;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            forum = (Forum) getArguments().getSerializable("forum_data");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentForumHotBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initRecyclerView();
        initPresenter();
        // 初始同步一次滚动开关（默认禁用，待外部展开后开启）
        setContentScrollable(scrollEnabled);
    }

    @SuppressLint("ClickableViewAccessibility")
    private void initRecyclerView() {
        RecyclerView recyclerView = binding.rvPosts;
        adapter = new PostForumAdapter(new PostForumAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(PostDisplayData data) {
                presenter.onPostClick(data);
            }
        });
        // 通过覆盖 LayoutManager 的滚动能力来控制禁滑
        LinearLayoutManager lm = new LinearLayoutManager(requireContext()) {
            @Override
            public boolean canScrollVertically() {
                return scrollEnabled && super.canScrollVertically();
            }
        };
        recyclerView.setLayoutManager(lm);
        recyclerView.setAdapter(adapter);

        // 触摸协调：当列表在顶部且向下滑动时允许父级拦截，使 BottomSheet 接管
        recyclerView.setOnTouchListener((v, e) -> {
            switch (e.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    lastY = e.getY();
                    // 初始根据开关决定是否禁止父级拦
                    v.getParent().requestDisallowInterceptTouchEvent(scrollEnabled);
                    break;
                case MotionEvent.ACTION_MOVE:
                    float dy = e.getY() - lastY; // dy>0 表示向下
                    boolean atTop = !recyclerView.canScrollVertically(-1);
                    boolean parentShouldHandle = (dy > 0 && atTop) || !scrollEnabled;
                    v.getParent().requestDisallowInterceptTouchEvent(!parentShouldHandle);
                    break;
                default:
                    break;
            }
            return false;
        });



        recyclerView.setNestedScrollingEnabled(true);
    }

    private void initPresenter() {
        presenter = new IForumHotPresenter(forum.getId());
        presenter.attachView(this);
        presenter.start();
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    // 对外提供滚动开关，供父容器（ForumHomeFragment）根据 BottomSheet 状态调用
    public void setContentScrollable(boolean enabled) {
        scrollEnabled = enabled;
        if (binding != null) {
            // 停止可能的惯性滚动，避免半禁半滚产生卡顿
            binding.rvPosts.stopScroll();
            binding.rvPosts.setNestedScrollingEnabled(enabled);
            binding.rvPosts.invalidate();
        }
    }

    @Override
    public void showPostList(List<PostDisplayData> data) {
        adapter.setPosts(data);
    }

    @Override
    public void showEmpty() {

    }

    @Override
    public void navigateToPostDetail(PostDisplayData data) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("post_data", data);
        PostDetailFragment fragment = new PostDetailFragment();
        fragment.setArguments(bundle);
        ((MainActivity) requireContext()).switchFragment(fragment, true);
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
