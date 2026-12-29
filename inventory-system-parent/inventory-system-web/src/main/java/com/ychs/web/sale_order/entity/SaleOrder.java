package com.ychs.web.sale_order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@TableName("sale_order")
public class SaleOrder implements Serializable {
private static final long serialVersionUID = 1L;
/**
* 订单id
*/
@TableId(value = "order_id", type = IdType.ASSIGN_ID)
private String orderId;
/**
* 商品id
*/
private Integer goodsId;
/**
* 供应商id
*/
private Integer supplierId;
/**
* 销售金额
*/
private BigDecimal salePrice;
/**
* 采购数量
*/
private Integer saleCount;
/**
* 生成时间
*/
@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
private Date createTime;
/**
* 订单确定状态 0：待确定 1：已确定
*/
private String status;
/**
* 销售人
*/
private Integer saleUser;
/**
* 销售人姓名
*/
@TableField(exist = false)
private String nickName;
//供应商名称
@TableField(exist = false)
private String supplierName;
//商品名称
@TableField(exist = false)
private String goodsName;
}