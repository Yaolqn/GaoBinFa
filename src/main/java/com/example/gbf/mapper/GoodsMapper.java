package com.example.gbf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.gbf.entity.Goods;
import com.example.gbf.vo.GoodsVo;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author Yaolqn
 * @since 2025-10-18
 */
public interface GoodsMapper extends BaseMapper<Goods> {

    //获取商品列表
    List<GoodsVo> findGoodsVo();

    //获取商品详情
    GoodsVo findGoodsVoByGoodsId(long goodsId);
}
