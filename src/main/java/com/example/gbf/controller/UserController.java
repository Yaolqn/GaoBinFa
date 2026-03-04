package com.example.gbf.controller;

import com.example.gbf.entity.User;
import com.example.gbf.rabbitmq.MQSender;
import com.example.gbf.vo.RespBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author Yaolqn
 * @since 2025-09-10
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private MQSender mqSender;

    //用户信息（测试）
    //2929
    @RequestMapping("/info")
    @ResponseBody
    public RespBean info(User user) {
        return RespBean.success(user);
    }

    //测试发送RabbitMQ消息
    @RequestMapping("/mq")
    @ResponseBody
    public void mq() {
        mqSender.send("Hello");
    }

    //fanout模式
    @RequestMapping("/mq/fanout")
    @ResponseBody
    public void mq01() {
        mqSender.send("Hello");
    }

    //direct模式
    @RequestMapping("/mq/direct01")
    @ResponseBody
    public void mq_direct01(){
        mqSender.sendDirect01("hello red");
    }

    @RequestMapping("/mq/direct02")
    @ResponseBody
    public void mq_direct02(){
        mqSender.sendDirect02("hello green");
    }

    //topic模式
    @RequestMapping("/mq/topic01")
    @ResponseBody
    public void mp_topic01(){
        mqSender.sendTopic01("hello red");
    }

    @RequestMapping("/mq/topic02")
    @ResponseBody
    public void mq_topic02(){
        mqSender.sendTopic02("hello green");
    }

    //header模式
    @RequestMapping("/mq/header01")
    @ResponseBody
    public void mq_header01(){
        mqSender.sendHeaders01("hello header01");
    }

    @RequestMapping("/mq/header02")
    @ResponseBody
    public void mq_header02(){
        mqSender.sendHeaders02("hello header02");
    }

}
