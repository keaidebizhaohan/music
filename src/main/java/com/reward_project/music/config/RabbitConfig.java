package com.reward_project.music.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Value("${rabbitmq.register-success-queue-name}")
    private String registerSuccessQueueName;
    @Value("${rabbitmq.register-success-exchange-name}")
    private String registerSuccessExchangeName;
    @Value("${rabbitmq.register-success-routing-name}")
    private String registerSuccessRoutingName;


    @Bean
    public Queue registerSuccessQueue() {
        return new Queue(registerSuccessQueueName, false);
    }

    @Bean
    //    Messages are not published directly to a queue; instead, the producer sends messages to an exchange.
    //    An exchange is responsible for routing the messages to different queues with the help of bindings and routing keys.
    //    A binding is a link between a queue and an exchange.
    public DirectExchange registerSuccessExchange() {
        return new DirectExchange(registerSuccessExchangeName);
    }

    @Bean
    public Binding registerSuccessBinding() {
        return BindingBuilder.bind(registerSuccessQueue()).to(registerSuccessExchange()).with(registerSuccessRoutingName);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Value("${rabbitmq.music-recommend-queue-name}")
    private String musicRecommendQueueName;
    @Value("${rabbitmq.music-recommend-exchange-name}")
    private String musicRecommendExchangeName;
    @Value("${rabbitmq.music-recommend-routing-name}")
    private String musicRecommendRoutingName;


    @Bean
    public Queue musicRecommendQueue() {
        return new Queue(musicRecommendQueueName, false);
    }

    @Bean
    //    Messages are not published directly to a queue; instead, the producer sends messages to an exchange.
    //    An exchange is responsible for routing the messages to different queues with the help of bindings and routing keys.
    //    A binding is a link between a queue and an exchange.
    public DirectExchange musicRecommendExchange() {
        return new DirectExchange(musicRecommendExchangeName);
    }

    @Bean
    public Binding musicRecommendBinding() {
        return BindingBuilder.bind(musicRecommendQueue()).to(musicRecommendExchange()).with(musicRecommendRoutingName);
    }
}
