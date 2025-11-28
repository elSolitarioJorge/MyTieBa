package com.example.mytieba.home;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.mytieba.R;
import com.example.mytieba.databinding.FragmentHomeBinding;
import com.example.mytieba.home.recommend.RecommendFragment;
import com.example.mytieba.home.recommend.all.view.AllFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {
    private FragmentHomeBinding binding;
    private List<String> mainTabs;
    private List<Fragment> fragments;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        initMainTabs();
        initViewPager();
        linkTabsToViewPager();
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, systemBars.top, 0, 0);
            return insets;
        });
    }

    private void initMainTabs() {
        mainTabs = List.of("关注", "推荐");
        fragments = new ArrayList<>();
        fragments.add(new AllFragment());
        fragments.add(new RecommendFragment());
    }

    private void initViewPager() {
        binding.vpMain.setAdapter(new FragmentStateAdapter(this) {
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
    }

    private void linkTabsToViewPager() {
        new TabLayoutMediator(binding.tlMain, binding.vpMain, (tab, position) ->{
            TextView tabView = new TextView(requireContext());
            tabView.setText(mainTabs.get(position));
            tabView.setGravity(Gravity.CENTER);
            tabView.setTextSize(position == 1 ? 18 : 15);
            tabView.setTypeface(position == 1 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            tabView.setTextColor(ContextCompat.getColorStateList(requireContext(), R.color.tab_text_color));

            tab.setCustomView(tabView);
        }).attach();
        binding.vpMain.setCurrentItem(1, false);

        binding.tlMain.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                TextView tabView = (TextView) tab.getCustomView();
                if (tabView != null) {
                    tabView.setTextSize(18);
                    tabView.setTypeface(Typeface.DEFAULT_BOLD);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                TextView tabView = (TextView) tab.getCustomView();
                if (tabView != null) {
                    tabView.setTextSize(15);
                    tabView.setTypeface(Typeface.DEFAULT);
                }
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
