package com.example.mytieba.forum.model;

import com.example.mytieba.data.DataRepository;
import com.example.mytieba.data.Forum;
import com.example.mytieba.forum.contract.ForumContract;

import java.util.List;

public class ForumModel implements ForumContract.Model {

    private final DataRepository repository = new DataRepository();

    @Override
    public void loadForums(ForumContract.OnLoadForumsCallback callback) {
        try {
            List<Forum> forums = repository.getForumList();
            if (callback != null) {
                callback.onSuccess(forums);
            }
        } catch (Exception e) {
            if (callback != null) {
                callback.onFailure("加载论坛列表失败: " + e.getMessage());
            }
        }
    }
}