package com.ychs.web.purchase_apply.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ychs.web.purchase_apply.entity.ApplyParm;
import com.ychs.web.purchase_apply.entity.PurchaseApply;
import com.ychs.web.purchase_order.entity.StockApplyParm;

public interface PurchaseApplyService extends IService<PurchaseApply> {
    //同意审核
    void doApplay(ApplyParm parm);
    //拒绝审核
    void returnApplay(ApplyParm parm);
    //减库存
    void subStock(StockApplyParm parm);
}