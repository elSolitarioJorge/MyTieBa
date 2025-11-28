package com.example.mytieba.home.recommend;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.mytieba.R;
import com.example.mytieba.databinding.FragmentRecommendBinding;
import com.example.mytieba.home.recommend.all.view.AllFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class RecommendFragment extends Fragment {
    private FragmentRecommendBinding binding;
    private List<String> secondTabs;
    private List<Fragment> fragments;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentRecommendBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initSecondTabs();
        initViewPager();
        linkTabsToViewPager();
    }

    private void initSecondTabs() {
        secondTabs = List.of("全部", "热门", "直播", "游戏", "数码",
                "娱乐", "影视", "校园", "动漫", "体育", "小说");
        fragments = new ArrayList<>();
        for (int i = 0; i < secondTabs.size(); i++) {
            fragments.add(new AllFragment());
        }

    }

    private void initViewPager() {
        binding.vpSecond.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                return fragments.get(position);
            }

            @Override
            public int getItemCount() {
                return fragments != null ? fragments.size() : 0;
            }
        });

        binding.vpSecond.setUserInputEnabled(false);
    }

    @SuppressLint("ClickableViewAccessibility")
    private void linkTabsToViewPager() {
        new TabLayoutMediator(binding.tlSecond, binding.vpSecond, (tab, position) -> {
            TextView tabView = new TextView(requireContext());
            tabView.setText(secondTabs.get(position));
            tabView.setGravity(Gravity.CENTER);
            tabView.setTextSize(13);
            tabView.setTextColor(ContextCompat.getColorStateList(requireContext(), R.color.tab_text_color));
            tabView.setTypeface(position == 0 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            tab.setCustomView(tabView);
        }).attach();

        binding.tlSecond.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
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

        binding.tlSecond.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_DOWN ||
                    event.getAction() == MotionEvent.ACTION_MOVE) {
                v.getParent().requestDisallowInterceptTouchEvent(true);
            }
            return false;
        });

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
