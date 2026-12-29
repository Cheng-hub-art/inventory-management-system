package com.ychs.web.goods.entity;

import lombok.Data;

@Data
public class GoodsParm {
    //当前第几页
    private Long currentPage;
    //没有查询的条数
    private Long pageSize;
    //商品名称
    private String goodsName;
    //供应商名称
    private String supplierName;
    //商品编号
    private String goodsCode;
}