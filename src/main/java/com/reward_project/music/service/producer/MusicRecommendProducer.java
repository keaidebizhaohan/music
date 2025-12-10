package com.reward_project.music.service.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.reward_project.music.constant.QueueConstant.MUSIC_RECOMMEND_EXCHANGE;
import static com.reward_project.music.constant.QueueConstant.MUSIC_RECOMMEND_ROUTING;

@Service
public class MusicRecommendProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sender(String musicName) {
        rabbitTemplate.convertAndSend(MUSIC_RECOMMEND_EXCHANGE, MUSIC_RECOMMEND_ROUTING, musicName);
    }
}
