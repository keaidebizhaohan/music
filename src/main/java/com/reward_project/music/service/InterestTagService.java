package com.reward_project.music.service;

import java.util.Set;

public interface InterestTagService {
    Set<Integer> searchTagUsers(String tagName);
    Set<Integer> searchTagUsersUnion(String... tags);
    void recommendMusicByEmail(String musicName);
}
