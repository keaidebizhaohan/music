package com.reward_project.music.controller.vo;

public class MusicDetailPageVO {
    private MusicVO musicVO;
    private BaseVO baseVO;

    public MusicVO getMusicVO() {
        return musicVO;
    }

    public void setMusicVO(MusicVO musicVO) {
        this.musicVO = musicVO;
    }

    public BaseVO getBaseVO() {
        return baseVO;
    }

    public void setBaseVO(BaseVO baseVO) {
        this.baseVO = baseVO;
    }

    public MusicDetailPageVO(MusicVO musicVO, BaseVO baseVO) {
        this.musicVO = musicVO;
        this.baseVO = baseVO;
    }

    public MusicDetailPageVO() {
    }

    @Override
    public String toString() {
        return "MusicDetailPageVO{" +
                "musicVO=" + musicVO +
                ", baseVO=" + baseVO +
                '}';
    }
}
