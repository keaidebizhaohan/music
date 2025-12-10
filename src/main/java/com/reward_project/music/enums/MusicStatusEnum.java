package com.reward_project.music.enums;

public enum MusicStatusEnum {
    ACTIVE("ACTIVE", "上架"),
    DEACTIVE("DEACTIVE", "下架");

    private String code;
    private String desc;

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    MusicStatusEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
