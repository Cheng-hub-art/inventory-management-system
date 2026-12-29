package com.ychs.web.sale_order.entity;

import lombok.Data;

@Data
public class SaleParm {
//当前第几页
private Long currentPage;
//没有查询的条数
private Long pageSize;
//供应商名称
private String supplierName;
//商品名称
private String goodsName;
//销售人姓名
private String nickName;
}