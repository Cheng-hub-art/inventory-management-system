package com.ychs.web.purchase_returning.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ychs.web.purchase_apply.entity.PurchaseApplyParm;
import com.ychs.web.purchase_returning.entity.PurchaseReturning;

public interface PurchaseReturningService extends IService<PurchaseReturning> {
    IPage<PurchaseReturning> getList(PurchaseApplyParm parm);
}