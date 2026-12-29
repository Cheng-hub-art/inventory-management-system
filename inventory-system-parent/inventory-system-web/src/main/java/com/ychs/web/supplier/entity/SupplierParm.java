package com.ychs.web.supplier.entity;

import lombok.Data;

@Data
public class SupplierParm {
    //当前第几页
    private Long currentPage;
    //每页查询的条数
    private Long pageSize;
    //供应商名称
    private String supplierName;
    //联系人
    private String linkUser;
    //联系电话
    private String linkPhone;
}