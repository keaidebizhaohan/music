package com.reward_project.music.controller.vo;

import java.util.List;

public class UserLikePageVO {
    private List<MusicVO> musicVOList;
    private BaseVO baseVO;

    public List<MusicVO> getMusicVOList() {
        return musicVOList;
    }

    public void setMusicVOList(List<MusicVO> musicVOList) {
        this.musicVOList = musicVOList;
    }

    public BaseVO getBaseVO() {
        return baseVO;
    }

    public void setBaseVO(BaseVO baseVO) {
        this.baseVO = baseVO;
    }

    @Override
    public String toString() {
        return "UserLikePageVO{" +
                "musicVOList=" + musicVOList +
                ", baseVO=" + baseVO +
                '}';
    }
}
