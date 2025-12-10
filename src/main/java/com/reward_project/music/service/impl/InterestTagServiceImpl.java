package com.reward_project.music.service.impl;

import com.reward_project.music.entity.Music;
import com.reward_project.music.integration.EmailIntegration;
import com.reward_project.music.mapper.MusicMapper;
import com.reward_project.music.repository.InterestTagRepository;
import com.reward_project.music.service.InterestTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.Set;

@Service
public class InterestTagServiceImpl implements InterestTagService {
    @Autowired
    private InterestTagRepository interestTagRepository;

    @Autowired
    private MusicMapper musicMapper;

    @Autowired
    private EmailIntegration emailIntegration;

    @Override
    public Set<Integer> searchTagUsers(String tagName) {
        return interestTagRepository.getUsers(tagName);
    }

    @Override
    public Set<Integer> searchTagUsersUnion(String... tags) {
        // 用户去重保证即使音乐有多个标签 用户对多个标签感兴趣 用户只会收到一封邮件
        Set<Integer> allUsers = new HashSet<>();
        for(String tag : tags) {
            Set<Integer> users = searchTagUsers(tag);
            allUsers.addAll(users);
        }
        return allUsers;
    }

    @Override
    @Transactional
    public void recommendMusicByEmail(String musicName) {
        Music music = musicMapper.queryByName(musicName);
        String tags = music.getTags();
        String[] tagsSplit = tags.split(",");
        Set<Integer> users = searchTagUsersUnion(tagsSplit);
        for(Integer user : users) {
            emailIntegration.sendMusicRecommendationEmail(user, musicName);
        }
    }
}
