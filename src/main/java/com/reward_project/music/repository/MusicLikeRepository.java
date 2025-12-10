package com.reward_project.music.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MusicLikeRepository {

    @Autowired
    private RedisTemplate redisTemplate;

    // expected output in Redis: musicLikes:1:1 (musicLikes:musicId:userId)
    // key: musicLikes:musicId; value: userId

    public void addLike(int musicId, int userId) {
        redisTemplate.opsForList().leftPush(buildKey(musicId), userId);
    }

    public void removeLike(int musicId, long count, int userId) {
        redisTemplate.opsForList().remove(buildKey(musicId), count, userId);
    }

    public List<Integer> showLikes(int musicId) {
        return redisTemplate.opsForList().range(buildKey(musicId), 0, -1);
    }

    private String buildKey(int musicId) {
        return "musicLikes:" + musicId + ":";
    }
}
