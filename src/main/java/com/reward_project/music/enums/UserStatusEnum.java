package com.reward_project.music.enums;

public enum UserStatusEnum {
    INIT("INIT", "注册，未激活"),
    ACTIVE("ACTIVE", "已激活"),
    DEACTIVE("DEACTIVE", "注销");

    private String code;
    private String desc;

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    UserStatusEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
