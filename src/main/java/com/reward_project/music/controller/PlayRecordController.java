package com.reward_project.music.controller;

import com.reward_project.music.controller.vo.BaseVO;
import com.reward_project.music.exception.SyncPlayRecordFailException;
import com.reward_project.music.integration.MusicPlayIntegration;
import com.reward_project.music.integration.cmd.PlayRecordCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/play/record")
public class PlayRecordController {

    @Autowired
    private MusicPlayIntegration musicPlayIntegration;

    @GetMapping("/get")
    public BaseVO getPlayRecord(@RequestBody PlayRecordCmd playRecordCmd) {
        long start = System.currentTimeMillis();
        long end;
        try {
            musicPlayIntegration.syncPlayRecord(playRecordCmd);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (SyncPlayRecordFailException e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(501, end - start, true, e.getMessage());
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, true, "下游获取异常，未知异常");
        }
    }
}
