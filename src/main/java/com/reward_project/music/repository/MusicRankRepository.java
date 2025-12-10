package com.reward_project.music.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public class MusicRankRepository {

    @Autowired
    private RedisTemplate redisTemplate;

    // redis中除了string中 其他都是一个key中绑定了很多个对象
    // hash有两层key 一个是key 一个是value中的key
    public void addMusic(int musicId) {
        redisTemplate.opsForZSet().addIfAbsent(buildKey(), musicId, 0.0);
    }

    public void deleteMusic(int musicId) {
        redisTemplate.opsForZSet().remove(buildKey(), musicId);
    }

    public void updateScore(int musicId, double delta) {
        redisTemplate.opsForZSet().incrementScore(buildKey(), musicId, delta);
    }

    public Double searchScoreByMusicId(int musicId) {
        return redisTemplate.opsForZSet().score(buildKey(), musicId);
    }

    public long searchRankByMusicId(int musicId) {
        return redisTemplate.opsForZSet().rank(buildKey(), musicId);
    }

    public Set<ZSetOperations.TypedTuple<Integer>> searchTopKeys(int n) {
        // zset有排序性质 必须用rangeWithScores
        return redisTemplate.opsForZSet().reverseRangeWithScores(buildKey(), 0, n);
    }

    private String buildKey() {
        return "musicRank";
    }

}
