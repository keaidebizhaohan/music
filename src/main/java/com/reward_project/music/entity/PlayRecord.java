package com.reward_project.music.entity;


import java.util.Date;

public class PlayRecord {
    private int id;
    private int userId;
    private int musicId;
    // 播放时间
    private Date playTime;
    private Date createTime;
    private Date updateTime;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public Date getPlayTime() {
        return playTime;
    }

    public void setPlayTime(Date playTime) {
        this.playTime = playTime;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public PlayRecord(int id, int userId, int musicId, Date playTime, Date createTime, Date updateTime) {
        this.id = id;
        this.userId = userId;
        this.musicId = musicId;
        this.playTime = playTime;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    public PlayRecord() {
    }

    @Override
    public String toString() {
        return "PlayRecord{" +
                "id=" + id +
                ", userId=" + userId +
                ", musicId=" + musicId +
                ", playTime=" + playTime +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }
}
