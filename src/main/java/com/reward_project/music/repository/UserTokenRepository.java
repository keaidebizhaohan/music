package com.reward_project.music.repository;

import com.reward_project.music.constant.MusicConstant;
import com.reward_project.music.entity.UserToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.concurrent.TimeUnit;

@Repository
public class UserTokenRepository {
    @Autowired
    private RedisTemplate redisTemplate;

    public void setToken(String userName, UserToken userToken) {
        redisTemplate.opsForValue().set(buildKey(userName), userToken, MusicConstant.TOKEN_EXPIRE_INTERVAL, TimeUnit.MILLISECONDS);
    }

    public UserToken getToken(String userName) {
        return (UserToken) redisTemplate.opsForValue().get(buildKey(userName));
    }

    public void deleteToken(String userName) {
        // 依据key 删除所有相关的缓存
        redisTemplate.delete(buildKey(userName));
    }

    private String buildKey(String userName) {
        return "userToken:" + userName;
    }
}
