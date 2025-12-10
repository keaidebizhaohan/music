package com.reward_project.music.controller.vo;

import java.util.BitSet;
import java.util.List;

public class MusicLikePageVO {
    private List<UserDigestVO> userDigestVOS;
    private BaseVO baseVO;

    public List<UserDigestVO> getUserDigestVOS() {
        return userDigestVOS;
    }

    public void setUserDigestVOS(List<UserDigestVO> userDigestVOS) {
        this.userDigestVOS = userDigestVOS;
    }

    public BaseVO getBaseVO() {
        return baseVO;
    }

    public void setBaseVO(BaseVO baseVO) {
        this.baseVO = baseVO;
    }

    @Override
    public String toString() {
        return "MusicLikePageVO{" +
                "userDigestVOS=" + userDigestVOS +
                ", baseVO=" + baseVO +
                '}';
    }
}
