package com.reward_project.music.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
// 通过set的方式记录所有interest tags 并将相关用户存入value
// 避免在数据库全表扫描找某个interest相应的用户
public class InterestTagRepository {
    @Autowired
    private RedisTemplate redisTemplate;

    public void add(String tagName, int userId) {
        // 对已有记录的快速修改
        redisTemplate.opsForSet().add(buildKey(tagName), userId);
    }

    public void delete(String tagName, int userId) {
        redisTemplate.opsForSet().remove(buildKey(tagName), userId);
    }

    public Set<Integer> getUsers(String tagName){
        return redisTemplate.opsForSet().members(buildKey(tagName));
    }

    public Set<Integer> usersUnion(String tagName1, String tagName2) {
        return redisTemplate.opsForSet().union(buildKey(tagName1), buildKey(tagName2));
    }

    private String buildKey(String tagName) {
        return "interestTag:" + tagName;
    }
}
