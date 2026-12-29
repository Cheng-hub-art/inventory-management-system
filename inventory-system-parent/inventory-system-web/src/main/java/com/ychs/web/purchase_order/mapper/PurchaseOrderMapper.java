package com.ychs.web.purchase_order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ychs.web.purchase_order.entity.PurchaseOrder;
import com.ychs.web.purchase_order.entity.PurchaseParm;
import com.ychs.web.purchase_order.entity.PurchaseTotal;
import com.ychs.web.purchase_order.entity.StockOrderParm;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zhangyucheng
 * @since 2026-08-10
 */
@Mapper
public interface PurchaseOrderMapper extends BaseMapper<PurchaseOrder> {
    IPage<PurchaseOrder> getList(IPage<PurchaseOrder> page, @Param("supplierName") String
            supplierName, @Param(
            "goodsName") String goodsName);
    //减库存
    void subStock(@Param("parm") StockOrderParm parm);
    //采购每月统计
    List<PurchaseTotal> getPurchaseTotal(IPage<PurchaseTotal> page, @Param("parm")
    PurchaseParm parm);
}
