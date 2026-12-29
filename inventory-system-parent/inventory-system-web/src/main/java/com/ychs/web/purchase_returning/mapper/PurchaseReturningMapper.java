package com.ychs.web.purchase_returning.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ychs.web.purchase_returning.entity.PurchaseReturning;
import org.apache.ibatis.annotations.Param;

/**
* <p>
* Mapper 接口
* </p>
*/
public interface PurchaseReturningMapper extends BaseMapper<PurchaseReturning> {
    IPage<PurchaseReturning> getList(IPage<PurchaseReturning> page, @Param("supplierName")
    String supplierName, @Param(
            "goodsName") String goodsName);
}