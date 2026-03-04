package com.example.gbf.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.gbf.entity.Order;
import com.example.gbf.entity.User;
import com.example.gbf.vo.GoodsVo;
import com.example.gbf.vo.OrderDetailVo;
import com.example.gbf.vo.RespBean;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author Yaolqn
 * @since 2025-10-18
 */
public interface OrderService extends IService<Order> {

    //秒杀
    Order seckill(User user, GoodsVo goods);

    //订单详情
    OrderDetailVo detail(Long orderId);

    //获取秒杀地址
    String createPath(User user, Long goodsId);

    //校验秒杀地址
    boolean checkPath(User user, Long goodsId, String path);

    //校验验证码
    boolean checkCaptcha(User user, Long goodsId, String captcha);
}
