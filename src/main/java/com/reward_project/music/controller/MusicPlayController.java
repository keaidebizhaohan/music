package com.reward_project.music.controller;

import com.reward_project.music.controller.vo.BaseVO;
import com.reward_project.music.exception.SyncPlayRecordFailException;
import com.reward_project.music.service.MusicPlayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/music/play")
public class MusicPlayController {

    @Autowired
    private MusicPlayService musicPlayService;

    @PostMapping("/test")
    public BaseVO play(int userId, int musicId, long duration, String theme, String prizeType, String prizeSubType) {
        long start = System.currentTimeMillis();
        long end;
        try {
            musicPlayService.play(userId, musicId, duration, theme, prizeType, prizeSubType);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (SyncPlayRecordFailException e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(501, end - start, false, e.getMessage());
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, false, "下游同步音乐播放时长失败，未知异常");
        }
    }
}
