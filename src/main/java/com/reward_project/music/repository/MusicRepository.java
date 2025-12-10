package com.reward_project.music.repository;

import com.reward_project.music.entity.Music;
import com.reward_project.music.mapper.MusicMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class MusicRepository {

    @Autowired
    private RedisTemplate redisTemplate;

    public void saveMusic(Music music) {
        redisTemplate.opsForValue().set(buildKey(music.getName()), music);
    }

    public Music getMusic(String musicName) {
        return (Music) redisTemplate.opsForValue().get(buildKey(musicName));
    }

    public void deleteMusic(String musicName) {
        redisTemplate.delete(buildKey(musicName));
    }

    private String buildKey(String musicName) {
        return "music:" + musicName;
    }
}
