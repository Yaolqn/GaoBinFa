package com.example.gbf.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.gbf.entity.SeckillOrder;
import com.example.gbf.entity.User;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author Yaolqn
 * @since 2025-10-18
 */
public interface SeckillOrderService extends IService<SeckillOrder> {

    //获取秒杀结果
    //orderId:成功，-1:秒杀失败，0:排队中
    Long getResult(User user, Long goodsId);
}
