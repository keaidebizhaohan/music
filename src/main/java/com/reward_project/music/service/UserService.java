package com.reward_project.music.service;

import com.reward_project.music.controller.cmd.UserLoginCmd;
import com.reward_project.music.controller.cmd.UserRegisterCmd;

import java.util.Set;

public interface UserService {
    void register(UserRegisterCmd userRegisterCmd);
    void activate(int userId, String registerCode);
    void resendRegisterCode(int userId);
    void login(UserLoginCmd userLoginCmd);
    void addTags(String userName, String... tags);
    void removeTags(String userName, String...tags);
    void updateTags(String userName, String... tags);
}
