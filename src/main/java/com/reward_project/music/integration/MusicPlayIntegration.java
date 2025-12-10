package com.reward_project.music.integration;

import com.reward_project.music.controller.vo.BaseVO;
import com.reward_project.music.exception.SyncPlayRecordFailException;
import com.reward_project.music.integration.cmd.PlayRecordCmd;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

@Repository
public class MusicPlayIntegration {

    @Autowired
    private RestTemplate restTemplate;

    private final static Logger logger = LoggerFactory.getLogger(MusicPlayIntegration.class);

    //参数为一个cmd
    public void syncPlayRecord(PlayRecordCmd playRecordCmd) {
        String url = "http://localhost:8083/music/play/sync";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<PlayRecordCmd> request = new HttpEntity<>(playRecordCmd, headers);
        ResponseEntity<BaseVO> exchange = restTemplate.exchange(url, HttpMethod.POST, request, BaseVO.class);
        if(!exchange.getBody().isSuccess()) {
            logger.error(String.format("下游同步播放记录异常，用户id为%d，音乐id为%d", playRecordCmd.getUserId(), playRecordCmd.getMusicId()));
            throw new SyncPlayRecordFailException(String.format("下游同步播放记录异常，用户id为%d，音乐id为%d", playRecordCmd.getUserId(), playRecordCmd.getMusicId()));
        }
    }
}
