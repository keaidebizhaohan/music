package com.reward_project.music.mapper;

import com.reward_project.music.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
    void add(User user);
    User queryById(int userId);
    User queryByName(String name);
    void update(User user);
    List<User> queryByIds(List<Integer> userIds);
}
