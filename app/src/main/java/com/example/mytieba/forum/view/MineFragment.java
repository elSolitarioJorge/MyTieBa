package com.example.mytieba.forum.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mytieba.adapter.ForumFollowAdapter;
import com.example.mytieba.adapter.ForumRecentlyAdapter;
import com.example.mytieba.data.Forum;
import com.example.mytieba.databinding.FragmentForumMineBinding;

import java.util.ArrayList;
import java.util.List;

public class MineFragment extends Fragment {

    private FragmentForumMineBinding binding;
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
        binding = FragmentForumMineBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initRecyclerView();
    }

    private void initRecyclerView() {
        RecyclerView rvRecently = binding.rvRecently;
        rvRecently.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        rvRecently.setAdapter(new ForumRecentlyAdapter(forums));
        rvRecently.setNestedScrollingEnabled(true);

        RecyclerView rvFollow = binding.rvFollow;
        GridLayoutManager layoutManager = new GridLayoutManager(getContext(), 2);
        rvFollow.setLayoutManager(layoutManager);
        rvFollow.setAdapter(new ForumFollowAdapter(forums));
        rvFollow.setNestedScrollingEnabled(true);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }
}
