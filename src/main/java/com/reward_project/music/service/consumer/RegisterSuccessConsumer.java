package com.reward_project.music.service.consumer;

import com.reward_project.music.entity.User;
import com.reward_project.music.exception.EmailFailedException;
import com.reward_project.music.integration.EmailIntegration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
@EnableRetry
public class RegisterSuccessConsumer {

    @Autowired
    private EmailIntegration emailIntegration;

    Logger logger = LoggerFactory.getLogger(RegisterSuccessConsumer.class);

    @RabbitListener(queues = "REGISTER_SUCCESS_QUEUE")
    @Retryable(value = {EmailFailedException.class}, maxAttempts = 3, backoff = @Backoff(1 * 60 * 1000L))
    public void listener(User user) {
        emailIntegration.sendRegisterSuccessEmail(user);
    }

    @Recover
    public void recover(User user) {
        logger.error(String.format("用户%s注册成功邮件发送失败", user.getName()));
    }
}

