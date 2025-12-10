package com.reward_project.music.controller.converter;

import com.reward_project.music.controller.vo.UserDigestVO;
import com.reward_project.music.entity.User;

import java.util.ArrayList;
import java.util.List;

public class UserDigestVOConverter {
    public static UserDigestVO convertToVO(User user) {
        UserDigestVO userDigestVO = new UserDigestVO();
        userDigestVO.setId(user.getId());
        userDigestVO.setName(user.getName());
        return userDigestVO;
    }

    public static List<UserDigestVO> convertToVOList(List<User> users) {
        List<UserDigestVO> userDigestVOS = new ArrayList<>();
        for(User user : users) {
            UserDigestVO userDigestVO = convertToVO(user);
            userDigestVOS.add(userDigestVO);
        }
        return userDigestVOS;
    }
}
