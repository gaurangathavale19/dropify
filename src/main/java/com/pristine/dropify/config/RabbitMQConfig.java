package com.pristine.dropify.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String CALL_QUEUE = "call_queue";
    public static final String CALL_EXCHANGE = "call_exchange";
    public static final String CALL_ROUTING_KEY = "call_routing_key";


    @Bean
    public Queue callQueue() {
        return new Queue(CALL_QUEUE, false);
    }

    @Bean
    public TopicExchange callExchange() {
        return new TopicExchange(CALL_EXCHANGE);
    }

    @Bean
    public Binding binding(Queue callQueue, TopicExchange callExchange) {
        return BindingBuilder.bind(callQueue).to(callExchange).with(CALL_ROUTING_KEY);
    }
}
