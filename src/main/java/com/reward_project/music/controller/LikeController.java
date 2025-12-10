package com.reward_project.music.controller;

import com.reward_project.music.controller.converter.MusicVOConverter;
import com.reward_project.music.controller.converter.UserDigestVOConverter;
import com.reward_project.music.controller.vo.*;
import com.reward_project.music.entity.Music;
import com.reward_project.music.entity.User;
import com.reward_project.music.service.LikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/like")
public class LikeController {

    @Autowired
    private LikeService likeService;

    @GetMapping("/addLike")
    public BaseVO addLike(int userId, int musicId) {
        long start = System.currentTimeMillis();
        long end;
        try {
            likeService.addLike(userId, musicId);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, true, "点赞失败，未知异常");
        }
    }

    @DeleteMapping("/removeLike")
    public BaseVO removeLike(int userId, int musicId) {
        long start = System.currentTimeMillis();
        long end;
        try {
            likeService.removeLike(userId, musicId);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, true, "取消点赞失败，未知异常");
        }
    }

    @GetMapping("/showUserLike")
    public UserLikePageVO showUserLike(int userId) {
        UserLikePageVO userLikePageVO = new UserLikePageVO();
        long start = System.currentTimeMillis();
        long end;
        try {
            List<Music> musicList = likeService.showUserLikes(userId);
            List<MusicVO> musicVOS = MusicVOConverter.convertToVOList(musicList);
            userLikePageVO.setMusicVOList(musicVOS);
            end = System.currentTimeMillis();
            userLikePageVO.setBaseVO(BaseVO.buildBaseVo(200, end - start, true, null));
            return userLikePageVO;
        } catch (Exception e) {
            end = System.currentTimeMillis();
            userLikePageVO.setBaseVO(BaseVO.buildBaseVo(500, end - start, true, "获取用户点赞列表失败，未知异常"));
            return userLikePageVO;
        }
    }

    @GetMapping("/showMusicLike")
    public MusicLikePageVO showMusicLike(int musicId) {
        MusicLikePageVO musicLikePageVO = new MusicLikePageVO();
        long start = System.currentTimeMillis();
        long end;
        try {
            List<User> users = likeService.showMusicLikes(musicId);
            List<UserDigestVO> userDigestVOS = UserDigestVOConverter.convertToVOList(users);
            musicLikePageVO.setUserDigestVOS(userDigestVOS);
            end = System.currentTimeMillis();
            musicLikePageVO.setBaseVO(BaseVO.buildBaseVo(200, end - start, true, null));
            return musicLikePageVO;
        } catch (Exception e) {
            end = System.currentTimeMillis();
            musicLikePageVO.setBaseVO(BaseVO.buildBaseVo(500, end - start, true, "获取音乐点赞列表失败，未知异常"));
            return musicLikePageVO;
        }
    }
}
