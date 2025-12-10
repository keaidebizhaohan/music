package com.reward_project.music.controller.converter;

import com.reward_project.music.controller.vo.MusicVO;
import com.reward_project.music.entity.Music;

import java.util.ArrayList;
import java.util.List;

public class MusicVOConverter {
    public static MusicVO convertToVO(Music music, int rank) {
        MusicVO musicVO = new MusicVO();
        musicVO.setName(music.getName());
        musicVO.setDuration(music.getDuration());
        musicVO.setPrice(music.getPrice());
        musicVO.setSinger(music.getSinger());
        musicVO.setLyrics(music.getLyrics());
        musicVO.setRank(rank);
        return musicVO;
    }

    public static List<MusicVO> convertToVOList(List<Music> music) {
        List<MusicVO> musicVOList = new ArrayList<>();
        for(int i = 0; i < music.size(); i++) {
            MusicVO musicVO = convertToVO(music.get(i), i + 1);
            musicVOList.add(musicVO);
        }
        return musicVOList;
    }
}
