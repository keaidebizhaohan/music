package com.reward_project.music.service;

import com.reward_project.music.controller.cmd.MusicCmd;
import com.reward_project.music.entity.Music;

import java.util.List;

public interface MusicService {
    List<Music> search(String content);
    void add(MusicCmd musicCmd);
    void delete(int musicId);
    void update(MusicCmd musicCmd);
    Music searchByName(String musicName);
    Music searchById(int musicId);
    void updateScore(int musicId, double delta);
//    double searchScoreByMusicId(int musicId);
    long searchRankByMusicId(int musicId);
    List<Music> searchTopMusics(int n);
}
