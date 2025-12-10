package com.reward_project.music.controller.vo;

public class MusicVO {
    private String name;
    private double duration;
    private double price;
    private String singer;
    private String lyrics;
    private int rank;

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

    public String getSinger() {
        return singer;
    }

    public void setSinger(String singer) {
        this.singer = singer;
    }

    public String getLyrics() {
        return lyrics;
    }

    public void setLyrics(String lyrics) {
        this.lyrics = lyrics;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public MusicVO(String name, double duration, double price, String singer, String lyrics, int rank) {
        this.name = name;
        this.duration = duration;
        this.price = price;
        this.singer = singer;
        this.lyrics = lyrics;
        this.rank = rank;
    }

    public MusicVO() {
    }

    @Override
    public String toString() {
        return "MusicVO{" +
                "name='" + name + '\'' +
                ", duration=" + duration +
                ", price=" + price +
                ", singer='" + singer + '\'' +
                ", lyrics='" + lyrics + '\'' +
                ", rank=" + rank +
                '}';
    }
}
