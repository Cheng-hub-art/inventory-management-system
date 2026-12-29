package com.ychs.web.purchase_apply.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ychs.web.purchase_apply.entity.PurchaseApply;
import com.ychs.web.purchase_order.entity.StockApplyParm;
import org.apache.ibatis.annotations.Param;

public interface PurchaseApplyMapper extends BaseMapper<PurchaseApply> {
    IPage<PurchaseApply> getList(IPage<PurchaseApply> page, @Param("supplierName") String
            supplierName, @Param(
            "goodsName") String goodsName);
    //减库存
    void subStock(@Param("parm") StockApplyParm parm);
}