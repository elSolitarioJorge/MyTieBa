package com.example.mytieba.forum.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mytieba.adapter.ForumSquareListAdapter;
import com.example.mytieba.adapter.ForumSquareTabsAdapter;
import com.example.mytieba.data.Forum;
import com.example.mytieba.databinding.FragmentForumSquareBinding;

import java.util.ArrayList;
import java.util.List;

public class SquareFragment extends Fragment {

    private FragmentForumSquareBinding binding;
    private List<String> tabs;
    private List<Forum> forums;

    @SuppressWarnings("unchecked")
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            forums = (ArrayList<Forum>) getArguments().getSerializable("forums");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentForumSquareBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initView();
    }

    private void initView() {
        initRecyclerView();
    }

    private void initRecyclerView() {
        RecyclerView rvTabs = binding.rvTabs;
        rvTabs.setLayoutManager(new LinearLayoutManager(requireContext()));
        tabs = List.of("推荐", "热门", "黑马", "游戏", "地区",
                "校园", "娱乐", "动漫", "数码", "体育",
                "情感", "直播", "小说", "影视综", "历史",
                "行业", "汽车", "音乐", "科学", "时尚",
                "搞笑", "财经", "摄影", "家居", "艺术", "旅游");
        rvTabs.setAdapter(new ForumSquareTabsAdapter(tabs));

        RecyclerView rvList = binding.rvList;
        rvList.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvList.setAdapter(new ForumSquareListAdapter(forums));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
