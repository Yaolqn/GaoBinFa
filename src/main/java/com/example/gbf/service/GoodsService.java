package com.example.gbf.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.gbf.entity.Goods;
import com.example.gbf.vo.GoodsVo;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author Yaolqn
 * @since 2025-10-18
 */
public interface GoodsService extends IService<Goods> {

    //获取商品列表
    List<GoodsVo> findGoodsVo();

    //获取商品详情
    GoodsVo findGoodsVoByGoodsId(long goodsId);
}
