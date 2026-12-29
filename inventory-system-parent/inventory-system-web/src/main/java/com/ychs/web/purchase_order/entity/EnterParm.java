package com.ychs.web.purchase_order.entity;

import lombok.Data;

@Data
public class EnterParm {
    /**
     * 采购单id
     */
     private Integer orderId;
    /**
     * 批号
     */
    private String batchNum;

    /**
     * 入库验货人
     */
    private String purchaseUser;
}