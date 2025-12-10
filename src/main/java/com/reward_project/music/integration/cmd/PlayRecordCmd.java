package com.reward_project.music.integration.cmd;

public class PlayRecordCmd {
    private int userId;
    private int musicId;
    private long duration;
    private String theme;
    private String prizeType;
    private String prizeSubType;

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public String getPrizeType() {
        return prizeType;
    }

    public void setPrizeType(String prizeType) {
        this.prizeType = prizeType;
    }

    public String getPrizeSubType() {
        return prizeSubType;
    }

    public void setPrizeSubType(String prizeSubType) {
        this.prizeSubType = prizeSubType;
    }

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

    public PlayRecordCmd(int userId, int musicId, long duration, String theme, String prizeType, String prizeSubType) {
        this.userId = userId;
        this.musicId = musicId;
        this.duration = duration;
        this.theme = theme;
        this.prizeType = prizeType;
        this.prizeSubType = prizeSubType;
    }

    public PlayRecordCmd() {
    }

    @Override
    public String toString() {
        return "PlayRecordCmd{" +
                "userId=" + userId +
                ", musicId=" + musicId +
                ", duration=" + duration +
                ", theme='" + theme + '\'' +
                ", prizeType='" + prizeType + '\'' +
                ", prizeSubType='" + prizeSubType + '\'' +
                '}';
    }
}
