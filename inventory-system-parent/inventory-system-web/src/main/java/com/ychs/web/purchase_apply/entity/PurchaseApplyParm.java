package com.ychs.web.purchase_apply.entity;

import lombok.Data;

@Data
public class PurchaseApplyParm {
     //当前第几页
    private Long currentPage;
    //没有查询的条数
    private Long pageSize;
    //供应商名称
    private String supplierName;
    //商品名称
    private String goodsName;
}
