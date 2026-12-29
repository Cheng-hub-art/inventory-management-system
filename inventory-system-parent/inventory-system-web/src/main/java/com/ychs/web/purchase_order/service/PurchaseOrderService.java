package com.ychs.web.purchase_order.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ychs.web.purchase_apply.entity.PurchaseApplyParm;
import com.ychs.web.purchase_order.entity.EnterParm;
import com.ychs.web.purchase_order.entity.PurchaseOrder;
import com.ychs.web.purchase_order.entity.PurchaseParm;
import com.ychs.web.purchase_order.entity.PurchaseTotal;
import com.ychs.web.purchase_returning.entity.ReturnParm;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zhangyucheng
 * @since 2026-08-10
 */
public interface PurchaseOrderService extends IService<PurchaseOrder> {
    IPage<PurchaseOrder> getList(PurchaseApplyParm parm);
    //验货入库
    void enterStock(EnterParm parm);
    //退货
    void returnStock(ReturnParm parm);
    //采购每月统计
    List<PurchaseTotal> getPurchaseTotal(PurchaseParm parm);
}
