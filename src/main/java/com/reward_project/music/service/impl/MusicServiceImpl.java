package com.reward_project.music.service.impl;

import com.reward_project.music.controller.cmd.MusicCmd;
import com.reward_project.music.entity.Music;
import com.reward_project.music.enums.MusicStatusEnum;
import com.reward_project.music.exception.AddMusicFailException;
import com.reward_project.music.exception.MusicRecommendFailException;
import com.reward_project.music.integration.EmailIntegration;
import com.reward_project.music.mapper.MusicMapper;
import com.reward_project.music.repository.InterestTagRepository;
import com.reward_project.music.repository.MusicRankRepository;
import com.reward_project.music.repository.MusicRepository;
import com.reward_project.music.service.MusicService;
import com.reward_project.music.service.UserService;
import com.reward_project.music.service.producer.MusicRecommendProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.*;


@Service
public class MusicServiceImpl implements MusicService {

    @Autowired
    private MusicMapper musicMapper;

    @Autowired
    private MusicRepository musicRepository;

    @Autowired
    private InterestTagRepository interestTagRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private EmailIntegration emailIntegration;

    @Autowired
    private MusicRecommendProducer musicRecommendProducer;

    @Autowired
    private MusicRankRepository musicRankRepository;

    Logger logger = LoggerFactory.getLogger(MusicServiceImpl.class);

    @Override
    public List<Music> search(String content) {
        return musicMapper.queryByNameOrLyrics(content);
    }

    @Override
    @Transactional
    public Music searchByName(String musicName) {
        Music music = musicRepository.getMusic(musicName);
        if(music != null) {
            return music;
        }
        Music music1 = musicMapper.queryByName(musicName);
        musicRepository.saveMusic(music1);
        return music1;
    }

    @Override
    public Music searchById(int musicId) {
        // todo: search from repo first; delete all repos
        return musicMapper.queryById(musicId);
    }

    @Override
    public void updateScore(int musicId, double delta) {
        musicRankRepository.updateScore(musicId, delta);
    }

//    @Override
//    public double searchScoreByMusicId(int musicId) {
//        return musicRankRepository.searchScoreByMusicId(musicId);
//    }

    @Override
    public long searchRankByMusicId(int musicId) {
        return musicRankRepository.searchRankByMusicId(musicId);
    }

    @Override
    public List<Music> searchTopMusics(int n) {
        // 排序后的music
        Set<ZSetOperations.TypedTuple<Integer>> rankedMusicIdSet = musicRankRepository.searchTopKeys(n);
        // 批量查询 通过musicId的list进行批量查询
        List<Integer> rankedMusicIdList = new ArrayList<>();
        for(ZSetOperations.TypedTuple<Integer> musicId : rankedMusicIdSet) {
            rankedMusicIdList.add(musicId.getValue());
        }
//        Iterator<ZSetOperations.TypedTuple<Integer>> iterator = rankedMusicIdSet.iterator();
//        while (iterator.hasNext()) {
//            ZSetOperations.TypedTuple<Integer> tuple = iterator.next();
//            Integer musicId = tuple.getValue();
//            Double score = tuple.getScore();
//
//            System.out.println("Music ID: " + musicId + ", Score: " + score);
//        }
//
//        return new ArrayList<>();
        return musicMapper.queryByIds(rankedMusicIdList);
    }

    @Override
    @Transactional
    public void add(MusicCmd musicCmd) {
        Music music = buildMusic(musicCmd);
        music.setStatus(MusicStatusEnum.ACTIVE.getCode());
        // music加入数据库
        try {
            musicMapper.add(music);
            // 需插入数据库 无id
            Music music1 = searchByName(music.getName());
            musicRankRepository.addMusic(music1.getId());
        } catch(Exception e) {
            throw new AddMusicFailException(String.format("上架音乐%s失败", musicCmd.getName()));
        }
        // 调下游邮件推荐音乐服务
        try {
            musicRecommendProducer.sender(musicCmd.getName());
        } catch(Exception e) {
            throw new MusicRecommendFailException(String.format("推荐音乐%s失败", musicCmd.getName()));
        }
    }

    private Music buildMusic(MusicCmd musicCmd) {
        Music music = new Music();
        music.setName(musicCmd.getName());
        music.setDuration(musicCmd.getDuration());
        music.setPrice(musicCmd.getPrice());
        music.setSource(musicCmd.getSource());
        music.setSinger(musicCmd.getSinger());
        music.setLyrics(musicCmd.getLyrics());
        music.setTags(buildTags(musicCmd.getTags()));
        return music;
    }

    // 传参数：最小可用原则
    private String buildTags(String[] tags) {
        StringBuilder tagsStr = new StringBuilder();
        for(String tag: tags) {
            tagsStr.append(tag).append(",");
        }
        tagsStr.deleteCharAt(tagsStr.length() - 1);
        return tagsStr.toString();
    }

    @Override
    @Transactional
    public void delete(int musicId) {
        Music music = musicMapper.queryById(musicId);
        // 数据库修改music状态并更新
        music.setStatus(MusicStatusEnum.DEACTIVE.getCode());
        musicMapper.update(music);
        // 过期music的所有缓存
        musicRepository.deleteMusic(music.getName());
        // 从排行榜删除当前音乐
        musicRankRepository.deleteMusic(musicId);
    }

    @Override
    public void update(MusicCmd musicCmd) {
        Music music = buildMusic(musicCmd);
        // 数据库更新music信息
        musicMapper.update(music);
        // 过期music的所有缓存
        musicRepository.deleteMusic(music.getName());
    }
}
