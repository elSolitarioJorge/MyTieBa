package com.example.mytieba.forum.view;

import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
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
import com.example.mytieba.data.Forum;
import com.example.mytieba.databinding.FragmentForumBinding;
import com.example.mytieba.forum.contract.ForumContract;
import com.example.mytieba.forum.presenter.ForumPresenter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class ForumFragment extends Fragment implements ForumContract.View {
    private FragmentForumBinding binding;
    private List<String> tabs;
    private List<Fragment> fragments;
    private ArrayList<Forum> forums;
    private ForumPresenter presenter;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentForumBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initView();
        initPresenter();
    }

    private void initView() {

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, systemBars.top, 0, 0);
            return insets;
        });
    }

    private void initPresenter() {
        this.presenter = new ForumPresenter();
        presenter.attachView(this);
        presenter.start();
    }

    private void initTabs() {
        tabs = List.of("我的吧", "吧广场");
        fragments = List.of(new MineFragment(), new SquareFragment());
    }

    private void initViewPager() {
        binding.vpForum.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                Fragment fragment = fragments.get(position);
                Bundle bundle = new Bundle();
                bundle.putSerializable("forums", forums);
                fragment.setArguments(bundle);
                return fragment;
            }

            @Override
            public int getItemCount() {
                return fragments != null ? fragments.size() : 0;
            }
        });
    }

    private void linkTabsToViewPager() {
        new TabLayoutMediator(binding.tlTitle, binding.vpForum, (tab, position) ->{
            TextView tabView = new TextView(requireContext());
            tabView.setText(tabs.get(position));
            tabView.setGravity(Gravity.CENTER);
            tabView.setTextSize(15);
            tabView.setTypeface(position == 0 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            tabView.setTextColor(ContextCompat.getColorStateList(requireContext(), R.color.tab_text_color));

            tab.setCustomView(tabView);
        }).attach();

        binding.tlTitle.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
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

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void showForumList(List<Forum> data) {
        this.forums = new ArrayList<>(data);
        initTabs();
        initViewPager();
        linkTabsToViewPager();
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
