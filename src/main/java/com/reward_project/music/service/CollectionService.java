package com.reward_project.music.service;

import com.reward_project.music.entity.Music;
import com.reward_project.music.entity.User;

import java.util.List;

public interface CollectionService {
    void addCollection(int userId, int musicId);
    void removeCollection(int userId, int musicId);
    List<Music> showUserCollections(int userId);
    List<User> showMusicCollections(int musicId);
}
