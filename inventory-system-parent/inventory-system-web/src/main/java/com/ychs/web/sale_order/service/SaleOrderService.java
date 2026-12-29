package com.ychs.web.sale_order.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ychs.web.home.entity.EcharTotalVo;
import com.ychs.web.home.entity.EchartsItem;
import com.ychs.web.purchase_order.entity.PurchaseParm;
import com.ychs.web.sale_order.entity.*;

import java.util.List;

/**
* <p>
* 服务类
* </p>
*
*/
public interface SaleOrderService extends IService<SaleOrder> {
    IPage<SaleOrder> getList(SaleParm parm);
    //订单确定
    void confirmOrder(SaleOrder saleOrder);
    //销售退货
    void subStock(SubOrderParm parm);
    List<EcharTotalVo> getEchartTotal();
    //首页热销商品
    List<EchartsItem> getHotGoods();
    //首页销售排行
    List<EchartsItem> getBestSale();
    //每月每个商品销售统计
    IPage<SaleOrderTotal> getSaleTotal(PurchaseParm parm);
    //查询每个销售人员每月的销售金额
    IPage<UserSaleTotal> getEverySaleTotal(EveryParm parm);
}