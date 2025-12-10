package com.reward_project.music.entity;

import java.util.Date;

public class Music {
    private int id;
    private String name;
    private double duration;
    private double price;
    private String source;
    private String singer;
    private String lyrics;
    private Date createTime;
    private Date updateTime;
    private String status;
    private String tags;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getLyrics() {
        return lyrics;
    }

    public void setLyrics(String lyrics) {
        this.lyrics = lyrics;
    }

    public String getSinger() {
        return singer;
    }

    public void setSinger(String singer) {
        this.singer = singer;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public Music(int id, String name, double duration, double price, String source, String singer, String lyrics, Date createTime, Date updateTime, String status, String tags) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.price = price;
        this.source = source;
        this.singer = singer;
        this.lyrics = lyrics;
        this.createTime = createTime;
        this.updateTime = updateTime;
        this.status = status;
        this.tags = tags;
    }

    public Music() {
    }

    @Override
    public String toString() {
        return "Music{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", duration=" + duration +
                ", price=" + price +
                ", source='" + source + '\'' +
                ", singer='" + singer + '\'' +
                ", lyrics='" + lyrics + '\'' +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                ", status='" + status + '\'' +
                ", tags='" + tags + '\'' +
                '}';
    }
}
