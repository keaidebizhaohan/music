package com.reward_project.music.service.consumer;

import com.reward_project.music.integration.EmailIntegration;
import com.reward_project.music.service.InterestTagService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MusicRecommendConsumer {

    @Autowired
    private EmailIntegration emailIntegration;

    @Autowired
    private InterestTagService interestTagService;

    @RabbitListener(queues = "MUSIC_RECOMMEND_QUEUE")
    public void listener(String musicName) {
        interestTagService.recommendMusicByEmail(musicName);
    }
}
