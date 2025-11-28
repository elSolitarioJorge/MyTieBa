package com.example.mytieba.forumhome;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.mytieba.data.Forum;
import com.example.mytieba.data.PostDisplayData;
import com.example.mytieba.databinding.FragmentForumHomeBinding;
import com.example.mytieba.forumhome.hot.view.ForumHotFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class ForumHomeFragment extends Fragment {
    private FragmentForumHomeBinding binding;
    private List<String> tabs;
    private List<Fragment> fragments;
    private Forum forum;
    private BottomSheetBehavior<View> behavior;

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
        binding = FragmentForumHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initView();
    }

    private void initView() {
        initBottomSheetAndPager();
        initTabsAndViewPager();
    }

    private void initBottomSheetAndPager() {

        binding.getRoot().post(() -> {
            int screenHeight = binding.getRoot().getHeight();
            int targetOffset = binding.topContent.getHeight();
            float targetRatio = 1 - (float) targetOffset / screenHeight;

            // 记录 BottomSheet 行为，用于后续根据状态控制子页滚动
            behavior = BottomSheetBehavior.from(binding.mcvBottomSheet);
            behavior.setFitToContents(false);       // 关闭“自动贴合内容”，改为用比例控制
            behavior.setHideable(false);            // 禁止完全隐藏
            behavior.setDraggable(true);            // 可以手动拖动

            behavior.setHalfExpandedRatio(targetRatio);
            behavior.setExpandedOffset(binding.toolbarShade.getHeight());
            behavior.setPeekHeight(screenHeight - targetOffset - dpToPx(48));
            behavior.setState(BottomSheetBehavior.STATE_HALF_EXPANDED);

            behavior.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() {
                private final int halfTop = binding.topContent.getHeight();
                private final int expandedTop = binding.toolbarShade.getHeight();

                @Override
                public void onStateChanged(@NonNull View bottomSheet, int newState) {
                    if (newState == BottomSheetBehavior.STATE_COLLAPSED) {
                        behavior.setState(BottomSheetBehavior.STATE_HALF_EXPANDED);
                    }
                    // 根据 BottomSheet 展开状态，控制当前页列表的滚动开关
                    updateChildScrollEnabled(newState == BottomSheetBehavior.STATE_EXPANDED);
                }

                @Override
                public void onSlide(@NonNull View bottomSheet, float slideOffset) {
                    int currentTop = binding.mcvBottomSheet.getTop();

                    float progress = (float) (halfTop - currentTop) / (halfTop - expandedTop);
                    progress = Math.max(0f, Math.min(1f, progress));

                    binding.ivAvatar.setAlpha(progress);
                    binding.tvNameForum.setAlpha(progress);
                    binding.toolbarShade.setAlpha(progress);
                }
            });
        });
    }

    private void initTabsAndViewPager() {
        tabs = List.of("精华", "热门", "最新", "视频", "吧友互助",
                "爆料校园", "水区", "问题区", "交易区", "新生专区");
        fragments = new ArrayList<>();
        for (int i = 0; i < tabs.size(); i++) {
            fragments.add(new ForumHotFragment());
        }
        binding.vpBottom.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                Fragment fragment = fragments.get(position);
                Bundle bundle = new Bundle();
                bundle.putSerializable("forum_data", forum);
                fragment.setArguments(bundle);
                return fragment;
            }

            @Override
            public int getItemCount() {
                return fragments != null ? fragments.size() : 0;
            }
        });

        new TabLayoutMediator(binding.tlBottom, binding.vpBottom, (tab, position) ->{
            TextView tabView = new TextView(requireContext());
            tabView.setText(tabs.get(position));
            tabView.setGravity(Gravity.CENTER);
            tabView.setTextSize(14);
            tabView.setTextColor(Color.BLACK);
            tabView.setTypeface(position == 1 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            tab.setCustomView(tabView);
        }).attach();
        binding.vpBottom.setCurrentItem(1, false);

        // 页切换后同步滚动开关，保持当前 BottomSheet 状态与子页一致
        binding.vpBottom.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                if (behavior != null) {
                    updateChildScrollEnabled(behavior.getState() == BottomSheetBehavior.STATE_EXPANDED);
                }
            }
        });

        binding.tlBottom.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                TextView tabView = (TextView) tab.getCustomView();
                if (tabView != null) {
                    tabView.setTypeface(Typeface.DEFAULT_BOLD);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                TextView tabView = (TextView) tab.getCustomView();
                if (tabView != null) {
                    tabView.setTypeface(Typeface.DEFAULT);
                }
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });

    }

    // 根据 BottomSheet 状态控制当前可见子 Fragment 的 RecyclerView 是否可滚动
    private void updateChildScrollEnabled(boolean enabled) {
        if (fragments == null || fragments.isEmpty() || binding == null) return;
        int index = binding.vpBottom.getCurrentItem();
        Fragment fragment = fragments.get(index);
        if (fragment instanceof ForumHotFragment) {
            ((ForumHotFragment) fragment).setContentScrollable(enabled);
        }
    }

    public int dpToPx(float dp) {
        float density = requireContext().getResources().getDisplayMetrics().density;
        return (int) (dp * density + 0.5f);
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
