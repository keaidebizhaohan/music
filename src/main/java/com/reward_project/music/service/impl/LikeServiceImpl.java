package com.reward_project.music.service.impl;
import com.reward_project.music.entity.Music;
import com.reward_project.music.entity.User;
import com.reward_project.music.mapper.MusicMapper;
import com.reward_project.music.mapper.UserMapper;
import com.reward_project.music.repository.MusicLikeRepository;
import com.reward_project.music.repository.UserLikeRepository;
import com.reward_project.music.service.LikeService;
import com.reward_project.music.service.MusicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LikeServiceImpl implements LikeService {

    @Autowired
    private UserLikeRepository userLikeRepository;

    @Autowired
    private MusicLikeRepository musicLikeRepository;

    @Autowired
    private MusicMapper musicMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private MusicService musicService;

    @Override
    @Transactional
    public void addLike(int userId, int musicId) {
        // add musicId to the userLikes list
        userLikeRepository.addLike(userId, musicId);
        // add userId to the musicLikes list
        musicLikeRepository.addLike(musicId, userId);
        // after a user likes a music, update the score so that the rank will be updated
        // assumption: a like will increase the score by 1.0
        musicService.updateScore(musicId, 1.0);
    }

    @Override
    @Transactional
    public void removeLike(int userId, int musicId) {
        // remove musicId from the userLikes list
        userLikeRepository.removeLike(userId, 1L, musicId);
        // remove userId from the musicLikes list
        musicLikeRepository.removeLike(musicId, 1L, userId);
        // after a user dislikes a music, update the score so that the rank will be updated
        // assumption: a like will decrease the score by 1.0
        musicService.updateScore(musicId, -1.0);
    }

    @Override
    public List<Music> showUserLikes(int userId) {
        List<Integer> musicIdList = userLikeRepository.showLikes(userId);
        return musicMapper.queryByIds(musicIdList);
    }

    @Override
    public List<User> showMusicLikes(int musicId) {
        List<Integer> userIdList = musicLikeRepository.showLikes(musicId);
        return userMapper.queryByIds(userIdList);
    }
}
