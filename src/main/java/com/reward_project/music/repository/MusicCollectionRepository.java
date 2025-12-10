package com.reward_project.music.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MusicCollectionRepository {

    @Autowired
    private RedisTemplate redisTemplate;

    // expected output in Redis: musicCollections:1:1 (musicCollections:musicId:userId)
    // key: musicCollections:musicId; value: userId

    public void addCollection(int musicId, int userId) {
        redisTemplate.opsForList().leftPush(buildKey(musicId), userId);
    }

    public void removeCollection(int musicId, long count, int userId) {
        redisTemplate.opsForList().remove(buildKey(musicId), count, userId);
    }

    public List<Integer> showCollections(int musicId) {
        return redisTemplate.opsForList().range(buildKey(musicId), 0, -1);
    }

    private String buildKey(int musicId) {
        return "musicCollections:" + musicId + ":";
    }
}
