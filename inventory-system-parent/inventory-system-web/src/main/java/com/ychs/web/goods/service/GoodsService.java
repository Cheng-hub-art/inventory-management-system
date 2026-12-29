package com.ychs.web.goods.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ychs.web.goods.entity.Goods;
import com.ychs.web.goods.entity.GoodsParm;
import com.ychs.web.goods.entity.StockParm;

public interface GoodsService extends IService<Goods> {
    IPage<Goods> getList(GoodsParm parm);
    //加库存
    void addStock(StockParm parm);
    //减库存
    void subStock(StockParm parm);
    //查询库存预警数量
    int getWarnCount();
}