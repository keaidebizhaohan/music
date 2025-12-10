package com.reward_project.music.service.impl;

import com.reward_project.music.entity.Music;
import com.reward_project.music.entity.User;
import com.reward_project.music.mapper.MusicMapper;
import com.reward_project.music.mapper.UserMapper;
import com.reward_project.music.repository.MusicCollectionRepository;
import com.reward_project.music.repository.UserCollectionRepository;
import com.reward_project.music.service.CollectionService;
import com.reward_project.music.service.MusicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CollectionServiceImpl implements CollectionService {

    @Autowired
    private UserCollectionRepository userCollectionRepository;

    @Autowired
    private MusicCollectionRepository musicCollectionRepository;

    @Autowired
    private MusicMapper musicMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private MusicService musicService;

    @Override
    @Transactional
    public void addCollection(int userId, int musicId) {
        // add musicId to the userCollections list
        userCollectionRepository.addCollection(userId, musicId);
        // add userId to the musicCollections list
        userCollectionRepository.addCollection(musicId, userId);
        // after a user collects a music, update the score so that the rank will be updated
        // assumption: a user collection will increase the score by 1.0
        musicService.updateScore(musicId, 1.0);
    }

    @Override
    @Transactional
    public void removeCollection(int userId, int musicId) {
        // remove musicId from the userCollections list
        userCollectionRepository.removeCollection(userId, 1L, musicId);
        // remove userId from the musicCollections list
        userCollectionRepository.removeCollection(musicId, 1L, userId);
        // after a user removes a music from the collection, update the score so that the rank will be updated
        // assumption: a user collection being removed will decrease the score by 1.0
        musicService.updateScore(musicId, -1.0);

    }

    @Override
    public List<Music> showUserCollections(int userId) {
        List<Integer> musicIdList = userCollectionRepository.showCollections(userId);
        return musicMapper.queryByIds(musicIdList);
    }

    @Override
    public List<User> showMusicCollections(int musicId) {
        List<Integer> userIdList = musicCollectionRepository.showCollections(musicId);
        return userMapper.queryByIds(userIdList);
    }
}
