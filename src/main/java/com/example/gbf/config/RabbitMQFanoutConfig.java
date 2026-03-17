package com.example.gbf.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


// 配置类
// 定义一个RabbitMQ的Fanout交换机配置类
@Configuration
public class RabbitMQFanoutConfig {

    private static final String QUEUE01 = "queue_fanout01";
    private static final String QUEUE02 = "queue_fanout02";
    private static final String EXCHANGE = "fanoutExchange";

    @Bean
    public Queue queue() {
        return new Queue("queue", true);//持久化
    }

    @Bean
    public Queue queue_fanout01() {
        return new Queue(QUEUE01);
    }

    @Bean
    public Queue queue_fanout02() {
        return new Queue(QUEUE02);
    }

    @Bean
    public FanoutExchange fanoutExchange() {
        return new FanoutExchange(EXCHANGE);
    }

    @Bean
    public Binding binding_fanout01() {
        return BindingBuilder.bind(queue_fanout01()).to(fanoutExchange());
    }

    @Bean
    public Binding binding_fanout02() {
        return BindingBuilder.bind(queue_fanout02()).to(fanoutExchange());
    }
}
