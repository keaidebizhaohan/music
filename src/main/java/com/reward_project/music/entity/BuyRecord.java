package com.reward_project.music.entity;
import java.util.Date;

public class BuyRecord {
    private int id;
    private int userId;
    private int musicId;
    private Date buyTime;
    private double price;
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

    public Date getBuyTime() {
        return buyTime;
    }

    public void setBuyTime(Date buyTime) {
        this.buyTime = buyTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public BuyRecord(int id, int userId, int musicId, Date buyTime, double price, Date createTime, Date updateTime) {
        this.id = id;
        this.userId = userId;
        this.musicId = musicId;
        this.buyTime = buyTime;
        this.price = price;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    public BuyRecord() {
    }

    @Override
    public String toString() {
        return "BuyRecord{" +
                "id=" + id +
                ", userId=" + userId +
                ", musicId=" + musicId +
                ", buyTime=" + buyTime +
                ", price=" + price +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }
}
