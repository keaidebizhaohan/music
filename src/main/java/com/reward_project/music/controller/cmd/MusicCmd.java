package com.reward_project.music.controller.cmd;

import java.util.Arrays;

public class MusicCmd {
    private String name;
    private double duration;
    private double price;
    private String source;
    private String singer;
    private String lyrics;
    private String[] tags;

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

    public String[] getTags() {
        return tags;
    }

    public void setTags(String[] tags) {
        this.tags = tags;
    }

    public MusicCmd(String name, double duration, double price, String source, String singer, String lyrics, String[] tags) {
        this.name = name;
        this.duration = duration;
        this.price = price;
        this.source = source;
        this.singer = singer;
        this.lyrics = lyrics;
        this.tags = tags;
    }

    public MusicCmd() {
    }

    @Override
    public String toString() {
        return "MusicCmd{" +
                "name='" + name + '\'' +
                ", duration=" + duration +
                ", price=" + price +
                ", source='" + source + '\'' +
                ", singer='" + singer + '\'' +
                ", lyrics='" + lyrics + '\'' +
                ", tags=" + Arrays.toString(tags) +
                '}';
    }
}
