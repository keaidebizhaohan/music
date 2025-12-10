package com.reward_project.music.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserLikeRepository {

    @Autowired
    private RedisTemplate redisTemplate;

    // expected output in Redis: userLikes:1:1 (userLikes:userId:musicId)
    // key: userLikes:userId; value: musicId

    public void addLike(int userId, int musicId) {
        redisTemplate.opsForList().leftPush(buildKey(userId), musicId);
    }

    public void removeLike(int userId, long count, int musicId) {
        redisTemplate.opsForList().remove(buildKey(userId), count, musicId);
    }

    public List<Integer> showLikes(int userId) {
        return redisTemplate.opsForList().range(buildKey(userId), 0, -1);
    }

    private String buildKey(int userId) {
        return "userLikes:" + userId + ":";
    }
}
