package com.reward_project.music.service.producer;

import com.reward_project.music.entity.User;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.reward_project.music.constant.QueueConstant.REGISTER_SUCCESS_EXCHANGE;
import static com.reward_project.music.constant.QueueConstant.REGISTER_SUCCESS_ROUTING;
@Service
public class RegisterSuccessProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sender(User user) {
        // 发的时候关注exchange和routing，接受的时候关注queue
        rabbitTemplate.convertAndSend(REGISTER_SUCCESS_EXCHANGE, REGISTER_SUCCESS_ROUTING, user);
    }
}
