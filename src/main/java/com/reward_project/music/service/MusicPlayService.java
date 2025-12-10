package com.reward_project.music.service;

public interface MusicPlayService {
    void play(int userId, int musicId, long duration, String theme, String prizeType, String prizeSubType);
}
