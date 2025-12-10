package com.reward_project.music.service;

import com.reward_project.music.entity.Music;
import com.reward_project.music.entity.User;

import java.util.List;

public interface LikeService {
    void addLike(int userId, int musicId);
    void removeLike(int userId, int musicId);
    List<Music> showUserLikes(int userId);
    List<User> showMusicLikes(int musicId);
}