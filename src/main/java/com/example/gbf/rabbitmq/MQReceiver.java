package com.example.gbf.rabbitmq;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.gbf.entity.SeckillMessage;
import com.example.gbf.entity.SeckillOrder;
import com.example.gbf.entity.User;
import com.example.gbf.service.GoodsService;
import com.example.gbf.service.OrderService;
import com.example.gbf.service.SeckillOrderService;
import com.example.gbf.utils.JsonUtil;
import com.example.gbf.vo.GoodsVo;
import com.example.gbf.vo.RespBean;
import com.example.gbf.vo.RespBeanEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MQReceiver {

    private final GoodsService goodsService;
    private final SeckillOrderService seckillOrderService;
    private final OrderService orderService;
    private final RedisTemplate<String, Object> redisTemplate;

    public MQReceiver(GoodsService goodsService, SeckillOrderService seckillOrderService,
                      OrderService orderService, RedisTemplate<String, Object> redisTemplate) {
        this.goodsService = goodsService;
        this.seckillOrderService = seckillOrderService;
        this.orderService = orderService;
        this.redisTemplate = redisTemplate;
    }

    @RabbitListener(queues = "queue")
    public void receive(Object msg) {
        log.info("接受消息:" + msg);
    }

    @RabbitListener(queues = "queue_fanout01")
    public void receive01(Object msg) {
        log.info("QUEUE01接受消息:" + msg);
    }

    @RabbitListener(queues = "queue_fanout02")
    public void receive02(Object msg) {
        log.info("QUEUE02接受消息:" + msg);
    }

    @RabbitListener(queues = "queue_direct01")
    public void receive03(Object msg){
        log.info("QUEUE01接收消息："+msg);
    }

    @RabbitListener(queues = "queue_direct02")
    public void receive04(Object msg){
        log.info("QUEUE02接收消息："+msg);
    }

    @RabbitListener(queues = "queue_topic01")
    public void receive05(Object msg){
        log.info("QUEUE01接受消息："+msg);
    }

    @RabbitListener(queues = "queue_topic02")
    public void receive06(Object msg){
        log.info("QUEUE02接受消息："+msg);
    }

    @RabbitListener(queues = "queue_header01")
    public void receive07(Message msg){
        log.info("QUEUE01接受Message对象："+msg);
        log.info("QUEUE01接受消息：" + new String(msg.getBody()));
    }

    @RabbitListener(queues = "queue_header02")
    public void receive08(Message msg){
        log.info("QUEUE02接受Message对象："+msg);
        log.info("QUEUE02接受消息" + new String(msg.getBody()));
    }

    //下单操作
    // 只判断库存、判断是否重复秒杀
    @RabbitListener(queues = "seckillQueue")
    public void receiveSeckill(String msg){
        log.info("接受的消息："+msg);
        SeckillMessage seckillMessage = JsonUtil.jsonStr2Object(msg, SeckillMessage.class);
        Long goodsId = seckillMessage.getGoodsId();
        User user = seckillMessage.getUser();
        //判断库存
        GoodsVo goodsVo = goodsService.findGoodsVoByGoodsId(goodsId);
        if (goodsVo.getStockCount() < 1) {
            return;
        }
        //判断是否重复抢购
        SeckillOrder seckillOrder = (SeckillOrder) redisTemplate.opsForValue().get("order:" + user.getId() + ":" + goodsId);
        if (seckillOrder != null) {
            return;
        }
        //下单
        orderService.seckill(user, goodsVo);

    }

}
