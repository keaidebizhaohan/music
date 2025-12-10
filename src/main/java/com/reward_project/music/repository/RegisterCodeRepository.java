package com.reward_project.music.repository;

import com.reward_project.music.constant.MusicConstant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.concurrent.TimeUnit;
@Repository
public class RegisterCodeRepository {
    @Autowired
    private RedisTemplate redisTemplate;

    public void saveRegisterCode(String userName,String registerCode) {
        // 过期时间+timeunit
        redisTemplate.opsForValue().set(buildKey(userName), registerCode, MusicConstant.REGISTER_CODE_EXPIRE_INTERVAL, TimeUnit.MILLISECONDS);
    }

    public String getRegisterCode(String userName) {
        return (String) redisTemplate.opsForValue().get(buildKey(userName));
    }

    private String buildKey(String userName) {
        return "registerCode:" + userName;
    }
}
