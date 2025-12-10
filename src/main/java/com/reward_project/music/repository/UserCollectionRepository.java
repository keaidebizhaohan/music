package com.reward_project.music.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserCollectionRepository {

    @Autowired
    private RedisTemplate redisTemplate;

    // expected output in Redis: userCollections:1:1 (userCollections:userId:musicId)
    // key: userCollections:userId; value: musicId

    public void addCollection(int userId, int musicId) {
        redisTemplate.opsForList().leftPush(buildKey(userId), musicId);
    }

    public void removeCollection(int userId, long count, int musicId) {
        redisTemplate.opsForList().remove(buildKey(userId), count, musicId);
    }

    public List<Integer> showCollections(int userId) {
        return redisTemplate.opsForList().range(buildKey(userId), 0, -1);
    }

    private String buildKey(int userId) {
        return "userCollections:" + userId + ":";
    }
}
