package com.reward_project.music.controller;

import com.reward_project.music.controller.converter.MusicVOConverter;
import com.reward_project.music.controller.converter.UserDigestVOConverter;
import com.reward_project.music.controller.vo.*;
import com.reward_project.music.entity.Music;
import com.reward_project.music.entity.User;
import com.reward_project.music.service.CollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/collection")
public class CollectionController {
    
    @Autowired
    private CollectionService collectionService;

    @GetMapping("/addCollection")
    public BaseVO addCollection(int userId, int musicId) {
        long start = System.currentTimeMillis();
        long end;
        try {
            collectionService.addCollection(userId, musicId);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, true, "收藏失败，未知异常");
        }
    }

    @DeleteMapping("/removeCollection")
    public BaseVO removeCollection(int userId, int musicId) {
        long start = System.currentTimeMillis();
        long end;
        try {
            collectionService.removeCollection(userId, musicId);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, true, "取消收藏失败，未知异常");
        }
    }

    @GetMapping("/showUserCollection")
    public UserCollectionPageVO showUserCollection(int userId) {
        UserCollectionPageVO userCollectionPageVO = new UserCollectionPageVO();
        long start = System.currentTimeMillis();
        long end;
        try {
            List<Music> musicList = collectionService.showUserCollections(userId);
            List<MusicVO> musicVOS = MusicVOConverter.convertToVOList(musicList);
            userCollectionPageVO.setMusicVOList(musicVOS);
            end = System.currentTimeMillis();
            userCollectionPageVO.setBaseVO(BaseVO.buildBaseVo(200, end - start, true, null));
            return userCollectionPageVO;
        } catch (Exception e) {
            end = System.currentTimeMillis();
            userCollectionPageVO.setBaseVO(BaseVO.buildBaseVo(500, end - start, true, "获取用户收藏列表失败，未知异常"));
            return userCollectionPageVO;
        }
    }

    @GetMapping("/showMusicCollection")
    public MusicCollectionPageVO showMusicCollection(int musicId) {
        MusicCollectionPageVO musicCollectionPageVO = new MusicCollectionPageVO();
        long start = System.currentTimeMillis();
        long end;
        try {
            List<User> users = collectionService.showMusicCollections(musicId);
            List<UserDigestVO> userDigestVOS = UserDigestVOConverter.convertToVOList(users);
            musicCollectionPageVO.setUserDigestVOS(userDigestVOS);
            end = System.currentTimeMillis();
            musicCollectionPageVO.setBaseVO(BaseVO.buildBaseVo(200, end - start, true, null));
            return musicCollectionPageVO;
        } catch (Exception e) {
            end = System.currentTimeMillis();
            musicCollectionPageVO.setBaseVO(BaseVO.buildBaseVo(500, end - start, true, "获取音乐收藏列表失败，未知异常"));
            return musicCollectionPageVO;
        }
    }
}
