package com.reward_project.music.service.impl;

import com.reward_project.music.entity.Music;
import com.reward_project.music.entity.User;
import com.reward_project.music.exception.MusicNotExistException;
import com.reward_project.music.exception.UserNotExistException;
import com.reward_project.music.integration.MusicPlayIntegration;
import com.reward_project.music.integration.cmd.PlayRecordCmd;
import com.reward_project.music.mapper.MusicMapper;
import com.reward_project.music.mapper.UserMapper;
import com.reward_project.music.service.MusicPlayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MusicPlayServiceImpl implements MusicPlayService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private MusicMapper musicMapper;

    @Autowired
    private MusicPlayIntegration musicPlayIntegration;

    @Override
    public void play(int userId, int musicId, long duration, String theme, String prizeType, String prizeSubType) {
        // check the existence of user and music
        checkUserExist(userId);
        checkMusicExist(musicId);

        // create a cmd and call the integration service to call the downstream service
        PlayRecordCmd playRecordCmd = new PlayRecordCmd();
        playRecordCmd.setUserId(userId);
        playRecordCmd.setMusicId(musicId);
        playRecordCmd.setDuration(duration);
        playRecordCmd.setTheme(theme);
        playRecordCmd.setPrizeType(prizeType);
        playRecordCmd.setPrizeSubType(prizeSubType);
        musicPlayIntegration.syncPlayRecord(playRecordCmd);
    }




    // 应该写在userService中
    // mapper只能被同类的service调用 userMapper只可被userService调用
    private void checkUserExist(int userId) {
        User user = userMapper.queryById(userId);
        if(user == null) {
            throw new UserNotExistException(String.format("用户%d不存在", userId));
        }
    }
    private void checkMusicExist(int musicId) {
        Music music = musicMapper.queryById(musicId);
        if(music == null) {
            throw new MusicNotExistException(String.format("音乐%d不存在", musicId));
        }
    }
}
