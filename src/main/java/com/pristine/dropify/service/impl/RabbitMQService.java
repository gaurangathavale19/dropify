package com.pristine.dropify.service.impl;

import com.pristine.dropify.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Configuration
public class RabbitMQService {

    @Bean
    public RabbitAdmin rabbitAdmin(ConnectionFactory connectionFactory) {
        return new RabbitAdmin(connectionFactory);
    }


//    private static final String RABBIT_API_URL = "http://localhost:15672/#/queues/%2F/" + RabbitMQConfig.CALL_QUEUE + "/get";
//    private static final String USERNAME = "guest";
//    private static final String PASSWORD = "guest";
//
//    public List<Object> getFullQueue() {
//        RestTemplate restTemplate = new RestTemplate();
//
//        Map<String, Object> body = new HashMap<>();
//        body.put("count", 10);
//        body.put("ackmode", "ack_requeue_true"); // requeue so messages aren't lost
//        body.put("encoding", "auto");
//        body.put("truncate", 50000);
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        headers.setBasicAuth(USERNAME, PASSWORD);
//
//        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
//
//        ResponseEntity<List> response = restTemplate.exchange(
//                RABBIT_API_URL,
//                HttpMethod.POST,
//                request,
//                List.class
//        );
//
//        return response.getBody();
//    }


}
