package com.example.gbf.config;

import com.rabbitmq.client.AMQP;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

// 配置类，定义一个RabbitMQ的Headers交换机配置类
@Configuration
public class RabbitMQHeadersConfig {

    private static final String Queue01 = "queue_header01";
    private static final String Queue02 = "queue_header02";
    private static final String Exchange = "headerExchange";

    @Bean
    public Queue queue_headers01() {
        return new Queue(Queue01);
    }

    @Bean
    public Queue queue_headers02() {
        return new Queue(Queue02);
    }

    @Bean
    public HeadersExchange headersExchange() {
        return new HeadersExchange(Exchange);
    }

    //Any存在匹配
    @Bean
    public Binding binding_headers01() {
        Map<String, Object> map = new HashMap<>();
        map.put("color", "red");
        map.put("speed", "low");
        return BindingBuilder.bind(queue_headers01()).to(headersExchange()).whereAny(map).match();
    }

    //All同时匹配
    @Bean
    public Binding binding_headers02() {
        Map<String, Object> map = new HashMap<>();
        map.put("color", "red");
        map.put("speed", "fast");
        return BindingBuilder.bind(queue_headers02()).to(headersExchange()).whereAll(map).match();
    }
}
