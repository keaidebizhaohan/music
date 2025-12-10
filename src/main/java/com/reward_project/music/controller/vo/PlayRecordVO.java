package com.reward_project.music.controller.vo;

public class PlayRecordVO {
    private int userId;
    private int musicId;
    private long duration;
    private BaseVO baseVO;

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getMusicId() {
        return musicId;
    }

    public void setMusicId(int musicId) {
        this.musicId = musicId;
    }

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public BaseVO getBaseVO() {
        return baseVO;
    }

    public void setBaseVO(BaseVO baseVO) {
        this.baseVO = baseVO;
    }

    public PlayRecordVO(int userId, int musicId, long duration, BaseVO baseVO) {
        this.userId = userId;
        this.musicId = musicId;
        this.duration = duration;
        this.baseVO = baseVO;
    }

    public PlayRecordVO() {
    }

    @Override
    public String toString() {
        return "PlayRecordVO{" +
                "userId=" + userId +
                ", musicId=" + musicId +
                ", duration=" + duration +
                ", baseVO=" + baseVO +
                '}';
    }
}
