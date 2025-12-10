package com.reward_project.music.controller.vo;

import java.util.List;

public class RankPageVO {
    private List<MusicVO> musicVOs;
    private BaseVO baseVO;

    public List<MusicVO> getMusicVOs() {
        return musicVOs;
    }

    public void setMusicVOs(List<MusicVO> musicVOs) {
        this.musicVOs = musicVOs;
    }

    public BaseVO getBaseVO() {
        return baseVO;
    }

    public void setBaseVO(BaseVO baseVO) {
        this.baseVO = baseVO;
    }

    public RankPageVO(List<MusicVO> musicVOs, BaseVO baseVO) {
        this.musicVOs = musicVOs;
        this.baseVO = baseVO;
    }

    public RankPageVO() {
    }

    @Override
    public String toString() {
        return "RankPageVO{" +
                "musicVO=" + musicVOs +
                ", baseVO=" + baseVO +
                '}';
    }
}
